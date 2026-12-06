package org.helex.forge.wearable.imp.apple;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.stream.Stream;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.events.Attribute;
import javax.xml.stream.events.StartElement;
import javax.xml.stream.events.XMLEvent;
import org.helex.forge.wearable.apple.HKActivityRingTotal;
import org.helex.forge.wearable.apple.HKActivitySummary;
import org.helex.forge.wearable.apple.HKCategorySample;
import org.helex.forge.wearable.apple.HKCharacteristic;
import org.helex.forge.wearable.apple.HKCorrelation;
import org.helex.forge.wearable.apple.HKHeartbeatSeriesSample;
import org.helex.forge.wearable.apple.HKMetadata;
import org.helex.forge.wearable.apple.HKObject;
import org.helex.forge.wearable.apple.HKQuantity;
import org.helex.forge.wearable.apple.HKQuantitySample;
import org.helex.forge.wearable.apple.HKSleepAnalysis;
import org.helex.forge.wearable.apple.HKWorkout;
import org.helex.forge.wearable.apple.HKWorkoutEvent;
import org.helex.forge.wearable.apple.HKWorkoutRoute;
import org.helex.forge.wearable.apple.HKWorkoutStatistics;
import org.helex.forge.wearable.imp.StreamingSpliterators;
import org.helex.forge.wearable.imp.WearableParser;

/**
 * Streaming parser for Apple Health's XML export format
 * (the {@code export.xml} produced by Health.app's "Export All Health Data").
 *
 * <p>Apple's export root is {@code <HealthData>} with one direct child per
 * sample: {@code <Record>} (quantity / category samples), {@code <Workout>}
 * (with nested {@code <WorkoutEvent>} / {@code <WorkoutRoute>}),
 * {@code <Correlation>} (blood-pressure pairs et al.), {@code <ActivitySummary>},
 * and the singleton {@code <Me>} / {@code <ExportDate>}. Because exports for
 * long-term users routinely exceed 1&nbsp;GB and contain millions of records,
 * this parser uses StAX (pull) and yields one POJO at a time — never reading
 * more of the document into memory than the currently-emitting element
 * requires.
 *
 * <p>Emitted shapes:
 *
 * <ul>
 *   <li>{@link HKQuantitySample} — every {@code <Record type="HKQuantityType…">}
 *   <li>{@link HKSleepAnalysis} — {@code <Record type="HKCategoryType…SleepAnalysis">}
 *   <li>{@link HKCategorySample} — every other {@code <Record type="HKCategoryType…">}
 *       (mindfulness, menstrual flow, etc.). Generic — {@code value} carries the
 *       raw HK enum-string until a typed subclass is added.
 *   <li>{@link HKWorkout} + {@link HKWorkoutRoute} — the workout itself (with
 *       events embedded as {@code workoutEvents[]}); each nested
 *       {@code <WorkoutRoute>} is emitted as a <strong>separate</strong> sibling
 *       record with {@code parentWorkoutUuid}
 *       linking back to the parent workout.
 *   <li>{@link HKCorrelation} — wraps its inner {@code <Record>} children as
 *       {@code objects[]}; the inner records are <em>not</em> also emitted
 *       standalone (they belong to the correlation).
 *   <li>{@link HKCharacteristic} — one record per {@code <Me>} element with the
 *       biographical attributes parsed off.
 *   <li>{@link HKActivitySummary} — one record per {@code <ActivitySummary>}
 *       (with three {@link HKActivityRingTotal} children for Move / Exercise /
 *       Stand).
 * </ul>
 *
 * <p>Apple's {@code startDate}/{@code endDate} attributes use the format
 * {@code yyyy-MM-dd HH:mm:ss Z}. The parser converts these to
 * {@link OffsetDateTime}; malformed values produce a parse-time
 * {@link RuntimeException} carrying the offending value.
 *
 * <p><b>Multi-emit per source element.</b> Some elements (notably
 * {@code <Workout>} with one or more {@code <WorkoutRoute>} children) produce
 * multiple records. The parser uses an internal FIFO queue: the primary
 * record (the workout) is returned first, the side-emitted records (the routes)
 * are returned on subsequent {@code nextSample()} calls before more XML is
 * read. This preserves the streaming contract — at most one record plus a
 * small queue is held in memory at once.
 */
public final class AppleHealthExportXmlParser implements WearableParser<Object> {

    /** Apple Health export date format — space-separated, with offset. */
    static final DateTimeFormatter APPLE_DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss Z", Locale.ROOT);

    private static final QName Q_TYPE = new QName("type");
    private static final QName Q_UNIT = new QName("unit");
    private static final QName Q_SUM = new QName("sum");
    private static final QName Q_AVERAGE = new QName("average");
    private static final QName Q_MINIMUM = new QName("minimum");
    private static final QName Q_MAXIMUM = new QName("maximum");
    private static final QName Q_START_DATE = new QName("startDate");
    private static final QName Q_END_DATE = new QName("endDate");
    private static final QName Q_VALUE = new QName("value");
    private static final QName Q_KEY = new QName("key");
    private static final QName Q_SOURCE_NAME = new QName("sourceName");
    private static final QName Q_BEAT_TIME = new QName("t");
    private static final QName Q_BEAT_GAP = new QName("gap");
    private static final QName Q_DATE = new QName("date");
    private static final QName Q_DATE_COMPONENTS = new QName("dateComponents");

    private static final QName Q_DURATION = new QName("duration");
    private static final QName Q_DURATION_UNIT = new QName("durationUnit");
    private static final QName Q_TOTAL_DISTANCE = new QName("totalDistance");
    private static final QName Q_TOTAL_DISTANCE_UNIT = new QName("totalDistanceUnit");
    private static final QName Q_TOTAL_ENERGY_BURNED = new QName("totalEnergyBurned");
    private static final QName Q_TOTAL_ENERGY_BURNED_UNIT = new QName("totalEnergyBurnedUnit");
    private static final QName Q_WORKOUT_ACTIVITY_TYPE = new QName("workoutActivityType");

    private static final QName Q_AEB = new QName("activeEnergyBurned");
    private static final QName Q_AEB_GOAL = new QName("activeEnergyBurnedGoal");
    private static final QName Q_AEB_UNIT = new QName("activeEnergyBurnedUnit");
    private static final QName Q_EXERCISE_TIME = new QName("appleExerciseTime");
    private static final QName Q_EXERCISE_TIME_GOAL = new QName("appleExerciseTimeGoal");
    private static final QName Q_STAND_HOURS = new QName("appleStandHours");
    private static final QName Q_STAND_HOURS_GOAL = new QName("appleStandHoursGoal");

    private static final String QUANTITY_TYPE_PREFIX = "HKQuantityTypeIdentifier";
    private static final String CATEGORY_TYPE_PREFIX = "HKCategoryTypeIdentifier";
    private static final String CATEGORY_VALUE_SLEEP_PREFIX = "HKCategoryValueSleepAnalysis";
    private static final String CORRELATION_TYPE_PREFIX = "HKCorrelationTypeIdentifier";
    private static final String WORKOUT_ACTIVITY_PREFIX = "HKWorkoutActivityType";
    private static final String WORKOUT_EVENT_TYPE_PREFIX = "HKWorkoutEventType";

    /** Apple's biographical attributes on {@code <Me>}. */
    private static final QName Q_BIOLOGICAL_SEX = new QName("HKCharacteristicTypeIdentifierBiologicalSex");

    private static final QName Q_BLOOD_TYPE = new QName("HKCharacteristicTypeIdentifierBloodType");
    private static final QName Q_DOB = new QName("HKCharacteristicTypeIdentifierDateOfBirth");
    private static final QName Q_FITZPATRICK = new QName("HKCharacteristicTypeIdentifierFitzpatrickSkinType");
    private static final QName Q_WHEELCHAIR = new QName("HKCharacteristicTypeIdentifierCardioFitnessMedicationsUse");
    // Apple uses ISO local-date for date-of-birth on <Me>.
    private static final DateTimeFormatter ME_DOB_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;

    @Override
    public Stream<Object> parse(InputStream input) throws IOException {
        XMLInputFactory factory = XMLInputFactory.newFactory();
        factory.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);
        factory.setProperty(XMLInputFactory.SUPPORT_DTD, false);

        XMLEventReader reader;
        try {
            reader = factory.createXMLEventReader(input);
        } catch (XMLStreamException e) {
            throw new IOException("Apple Health XML: failed to open reader", e);
        }

        Deque<Object> pending = new ArrayDeque<>();
        Iterator<Object> iterator = StreamingSpliterators.pullIterator(() -> nextSample(reader, pending));

        return StreamingSpliterators.stream(iterator, () -> {
            try {
                reader.close();
            } catch (XMLStreamException ignore) {
            }
            try {
                input.close();
            } catch (IOException ignore) {
            }
        });
    }

    /**
     * Pull the next emittable sample. If the side-emit queue has anything
     * (e.g. routes left over from a previous workout), drain that first;
     * otherwise advance the XML reader and dispatch.
     */
    private Object nextSample(XMLEventReader reader, Deque<Object> pending) {
        if (!pending.isEmpty()) return pending.pollFirst();
        try {
            while (reader.hasNext()) {
                XMLEvent event = reader.nextEvent();
                if (!event.isStartElement()) continue;
                StartElement el = event.asStartElement();
                String name = el.getName().getLocalPart();
                switch (name) {
                    case "Record" -> {
                        HKObject sample = parseRecord(reader, el);
                        if (sample != null) return sample;
                    }
                    case "Workout" -> {
                        HKObject sample = parseWorkout(reader, el, pending);
                        if (sample != null) return sample;
                    }
                    case "Correlation" -> {
                        HKObject sample = parseCorrelation(reader, el);
                        if (sample != null) return sample;
                    }
                    case "HeartbeatSeries" -> {
                        HKObject sample = parseHeartbeatSeries(reader, el);
                        if (sample != null) return sample;
                    }
                    case "ActivitySummary" -> {
                        Object sample = parseActivitySummary(el);
                        skipToEnd(reader, "ActivitySummary");
                        if (sample != null) return sample;
                    }
                    case "Me" -> {
                        Object sample = parseMe(el);
                        skipToEnd(reader, "Me");
                        if (sample != null) return sample;
                    }
                    default -> {
                        /* HealthData / ExportDate / inline DTD content: keep walking. */
                    }
                }
            }
            return null;
        } catch (XMLStreamException e) {
            throw new RuntimeException("Apple Health XML: parse error", e);
        }
    }

    // ────────────────────────────────────────────────────────────────────
    // <Record>
    // ────────────────────────────────────────────────────────────────────

    /**
     * Parse a {@code <Record>} element. Quantity records become
     * {@link HKQuantitySample}; {@code SleepAnalysis} category records become
     * {@link HKSleepAnalysis}; other category records become a generic
     * {@link HKCategorySample}; everything else is skipped.
     */
    private HKObject parseRecord(XMLEventReader reader, StartElement el) throws XMLStreamException {
        String type = attr(el, Q_TYPE);
        if (type == null) {
            skipElement(reader, "Record");
            return null;
        }
        if (type.startsWith(QUANTITY_TYPE_PREFIX)) {
            return parseQuantitySample(reader, el, type.substring(QUANTITY_TYPE_PREFIX.length()));
        }
        if (type.startsWith(CATEGORY_TYPE_PREFIX)) {
            String catSuffix = type.substring(CATEGORY_TYPE_PREFIX.length());
            if ("SleepAnalysis".equals(catSuffix)) {
                return parseSleepAnalysis(reader, el);
            }
            return parseGenericCategorySample(reader, el, catSuffix);
        }
        skipElement(reader, "Record");
        return null;
    }

    private HKQuantitySample parseQuantitySample(XMLEventReader reader, StartElement el, String quantityTypeSuffix)
            throws XMLStreamException {
        HKQuantitySample s = new HKQuantitySample();
        s.setUuid(UUID.randomUUID().toString());
        s.setQuantityType(lowerFirst(quantityTypeSuffix));
        s.setStartDate(parseDate(attr(el, Q_START_DATE)));
        s.setEndDate(parseDate(attr(el, Q_END_DATE)));

        String unit = attr(el, Q_UNIT);
        String valueStr = attr(el, Q_VALUE);
        if (unit != null && valueStr != null) {
            HKQuantity q = new HKQuantity();
            q.setUnit(unit);
            try {
                q.setValue(new BigDecimal(valueStr));
            } catch (NumberFormatException e) {
                throw new RuntimeException(
                        "Apple Health XML: non-numeric value '" + valueStr + "' for type " + quantityTypeSuffix, e);
            }
            s.setQuantity(q);
        }

        readMetadataChildrenInto(reader, "Record", attr(el, Q_SOURCE_NAME), s::getMetadata, s::setMetadata, s);
        return s;
    }

    private HKSleepAnalysis parseSleepAnalysis(XMLEventReader reader, StartElement el) throws XMLStreamException {
        HKSleepAnalysis s = new HKSleepAnalysis();
        s.setUuid(UUID.randomUUID().toString());
        s.setCategoryType("sleepAnalysis");
        s.setStartDate(parseDate(attr(el, Q_START_DATE)));
        s.setEndDate(parseDate(attr(el, Q_END_DATE)));

        String rawValue = attr(el, Q_VALUE);
        if (rawValue != null && rawValue.startsWith(CATEGORY_VALUE_SLEEP_PREFIX)) {
            s.setStage(lowerFirst(rawValue.substring(CATEGORY_VALUE_SLEEP_PREFIX.length())));
        } else if (rawValue != null) {
            s.setStage(rawValue);
        }

        readMetadataChildrenInto(reader, "Record", attr(el, Q_SOURCE_NAME), s::getMetadata, s::setMetadata, null);
        return s;
    }

    /**
     * Generic {@code <Record type="HKCategoryType…X">} for category samples
     * we don't have a typed subclass for yet (mindfulness, menstrual flow,
     * cervical mucus, …). The raw HK value-string is preserved verbatim — a
     * future iteration can add typed subclasses without losing data.
     */
    private HKCategorySample parseGenericCategorySample(XMLEventReader reader, StartElement el, String catSuffix)
            throws XMLStreamException {
        HKCategorySample s = new HKCategorySample();
        s.setUuid(UUID.randomUUID().toString());
        s.setCategoryType(lowerFirst(catSuffix));
        s.setStartDate(parseDate(attr(el, Q_START_DATE)));
        s.setEndDate(parseDate(attr(el, Q_END_DATE)));

        String rawValue = attr(el, Q_VALUE);
        if (rawValue != null) {
            // Apple's category values are sometimes integers ("0", "1") and
            // sometimes enum-strings (e.g. "HKCategoryValueMindfulSession"). For
            // the generic parser we surface the integer when it's parseable and
            // fall back to leaving it null otherwise (the typed subclass parser
            // — see HKSleepAnalysis — handles the enum-string form).
            try {
                s.setValue(Integer.parseInt(rawValue));
            } catch (NumberFormatException ignore) {
                // Not an integer; leave value null and surface the string in metadata for fidelity.
                List<HKMetadata.Entry> stash = new ArrayList<>();
                addEntry(stash, "HKCategoryRawValue", rawValue);
                HKMetadata md = new HKMetadata();
                md.setEntry(stash);
                s.setMetadata(md);
            }
        }

        readMetadataChildrenInto(reader, "Record", attr(el, Q_SOURCE_NAME), s::getMetadata, s::setMetadata, null);
        return s;
    }

    // ────────────────────────────────────────────────────────────────────
    // <Workout> + <WorkoutEvent> + <WorkoutRoute>
    // ────────────────────────────────────────────────────────────────────

    /**
     * Parse a {@code <Workout>} element. Returns the {@link HKWorkout} as the
     * primary record; pushes any {@link HKWorkoutRoute} side-emits onto
     * {@code pending} so they're returned on subsequent {@code nextSample}
     * calls. {@code <WorkoutEvent>} children are embedded as
     * {@link HKWorkout#setWorkoutEvents}.
     */
    private HKWorkout parseWorkout(XMLEventReader reader, StartElement el, Deque<Object> pending)
            throws XMLStreamException {
        HKWorkout w = new HKWorkout();
        w.setUuid(UUID.randomUUID().toString());

        String activity = attr(el, Q_WORKOUT_ACTIVITY_TYPE);
        if (activity != null && activity.startsWith(WORKOUT_ACTIVITY_PREFIX)) {
            w.setWorkoutActivityType(lowerFirst(activity.substring(WORKOUT_ACTIVITY_PREFIX.length())));
        } else if (activity != null) {
            w.setWorkoutActivityType(activity);
        }
        w.setStartDate(parseDate(attr(el, Q_START_DATE)));
        w.setEndDate(parseDate(attr(el, Q_END_DATE)));

        String durRaw = attr(el, Q_DURATION);
        String durUnit = attr(el, Q_DURATION_UNIT);
        if (durRaw != null) {
            try {
                BigDecimal d = new BigDecimal(durRaw);
                BigDecimal seconds = switch (durUnit == null ? "min" : durUnit) {
                    case "s", "sec" -> d;
                    case "min" -> d.multiply(BigDecimal.valueOf(60));
                    case "h", "hr" -> d.multiply(BigDecimal.valueOf(3600));
                    default -> d;
                };
                w.setDuration(seconds);
            } catch (NumberFormatException e) {
                throw new RuntimeException("Apple Health XML: bad workout duration '" + durRaw + "'", e);
            }
        }

        String distRaw = attr(el, Q_TOTAL_DISTANCE);
        if (distRaw != null) {
            HKQuantity q = new HKQuantity();
            q.setUnit(attr(el, Q_TOTAL_DISTANCE_UNIT) == null ? "km" : attr(el, Q_TOTAL_DISTANCE_UNIT));
            q.setValue(new BigDecimal(distRaw));
            w.setTotalDistance(q);
        }

        String enRaw = attr(el, Q_TOTAL_ENERGY_BURNED);
        if (enRaw != null) {
            HKQuantity q = new HKQuantity();
            q.setUnit(attr(el, Q_TOTAL_ENERGY_BURNED_UNIT) == null ? "kcal" : attr(el, Q_TOTAL_ENERGY_BURNED_UNIT));
            q.setValue(new BigDecimal(enRaw));
            w.setTotalEnergyBurned(q);
        }

        // Walk children: <WorkoutEvent> embed, <WorkoutStatistics> embed, <WorkoutRoute> side-emit,
        // <MetadataEntry> embed in workout's metadata.
        List<HKWorkoutEvent> events = new ArrayList<>();
        List<HKWorkoutStatistics> statistics = new ArrayList<>();
        List<HKMetadata.Entry> metaEntries = new ArrayList<>();
        String sourceName = attr(el, Q_SOURCE_NAME);
        if (sourceName != null) addEntry(metaEntries, "HKSourceName", sourceName);
        while (reader.hasNext()) {
            XMLEvent ev = reader.nextEvent();
            if (ev.isEndElement() && ev.asEndElement().getName().getLocalPart().equals("Workout")) break;
            if (!ev.isStartElement()) continue;

            StartElement child = ev.asStartElement();
            String childName = child.getName().getLocalPart();
            switch (childName) {
                case "WorkoutEvent" -> {
                    events.add(parseWorkoutEvent(child));
                    skipElement(reader, "WorkoutEvent");
                }
                case "WorkoutStatistics" -> {
                    HKWorkoutStatistics st = parseWorkoutStatistics(child);
                    if (st != null) statistics.add(st);
                    skipElement(reader, "WorkoutStatistics");
                }
                case "WorkoutRoute" -> {
                    HKWorkoutRoute route = parseWorkoutRoute(reader, child, w.getUuid());
                    pending.addLast(route);
                }
                case "MetadataEntry" -> {
                    String k = attr(child, Q_KEY);
                    String v = attr(child, Q_VALUE);
                    if (k != null) addEntry(metaEntries, k, v);
                    skipElement(reader, "MetadataEntry");
                }
                default -> skipElement(reader, childName);
            }
        }

        if (!events.isEmpty()) w.setWorkoutEvents(events);
        if (!statistics.isEmpty()) {
            w.setWorkoutStatistics(statistics);
            // Newer exports carry the totals only as statistics; the legacy attributes win when both are present.
            if (w.getTotalDistance() == null) w.setTotalDistance(statisticSum(statistics, "distance"));
            if (w.getTotalEnergyBurned() == null)
                w.setTotalEnergyBurned(statisticSum(statistics, "activeEnergyBurned"));
        }
        if (!metaEntries.isEmpty()) {
            HKMetadata md = new HKMetadata();
            md.setEntry(metaEntries);
            w.setMetadata(md);
        }
        return w;
    }

    /**
     * {@code <WorkoutStatistics type="HKQuantityTypeIdentifierHeartRate" startDate endDate average minimum maximum
     * unit/>} or {@code … sum unit/>}. A statistics element without a type is left out; an unparseable number is
     * left null rather than failing the export.
     */
    private HKWorkoutStatistics parseWorkoutStatistics(StartElement el) {
        String type = attr(el, Q_TYPE);
        if (type == null) return null;
        HKWorkoutStatistics st = new HKWorkoutStatistics();
        st.setQuantityType(
                type.startsWith(QUANTITY_TYPE_PREFIX)
                        ? lowerFirst(type.substring(QUANTITY_TYPE_PREFIX.length()))
                        : type);
        st.setStartDate(parseDate(attr(el, Q_START_DATE)));
        st.setEndDate(parseDate(attr(el, Q_END_DATE)));
        st.setSum(decimalOrNull(attr(el, Q_SUM)));
        st.setAverage(decimalOrNull(attr(el, Q_AVERAGE)));
        st.setMinimum(decimalOrNull(attr(el, Q_MINIMUM)));
        st.setMaximum(decimalOrNull(attr(el, Q_MAXIMUM)));
        st.setUnit(attr(el, Q_UNIT));
        return st;
    }

    /**
     * The summed statistic whose quantity type starts with {@code prefix} ({@code distance} matches
     * distanceWalkingRunning, distanceCycling, …), as a quantity in its own unit; null when none has a sum.
     */
    private static HKQuantity statisticSum(List<HKWorkoutStatistics> statistics, String prefix) {
        for (HKWorkoutStatistics st : statistics) {
            if (st.getSum() != null
                    && st.getQuantityType() != null
                    && st.getQuantityType().startsWith(prefix)) {
                HKQuantity q = new HKQuantity();
                q.setValue(st.getSum());
                q.setUnit(st.getUnit());
                return q;
            }
        }
        return null;
    }

    private static BigDecimal decimalOrNull(String raw) {
        if (raw == null || raw.isBlank()) return null;
        try {
            return new BigDecimal(raw.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private HKWorkoutEvent parseWorkoutEvent(StartElement el) {
        HKWorkoutEvent ev = new HKWorkoutEvent();
        String t = attr(el, Q_TYPE);
        if (t != null && t.startsWith(WORKOUT_EVENT_TYPE_PREFIX)) {
            ev.setType(lowerFirst(t.substring(WORKOUT_EVENT_TYPE_PREFIX.length())));
        } else {
            ev.setType(t);
        }
        OffsetDateTime start = parseDate(attr(el, Q_DATE)); // Apple uses `date` for the moment
        if (start == null) start = parseDate(attr(el, Q_START_DATE));
        OffsetDateTime end = parseDate(attr(el, Q_END_DATE));
        if (end == null) end = start;
        if (start != null) {
            HKWorkoutEvent.DateInterval di = new HKWorkoutEvent.DateInterval();
            di.setStart(start);
            di.setEnd(end);
            ev.setDateInterval(di);
        }
        return ev;
    }

    private HKWorkoutRoute parseWorkoutRoute(XMLEventReader reader, StartElement el, String parentUuid)
            throws XMLStreamException {
        HKWorkoutRoute route = new HKWorkoutRoute();
        route.setUuid(UUID.randomUUID().toString());
        route.setParentWorkoutUuid(parentUuid);
        route.setStartDate(parseDate(attr(el, Q_START_DATE)));
        route.setEndDate(parseDate(attr(el, Q_END_DATE)));

        // Apple's route element wraps a <FileReference path="..."/> pointing
        // at a separate GPX file — surface the path on the route so consumers
        // can fetch the locations on demand.
        while (reader.hasNext()) {
            XMLEvent ev = reader.nextEvent();
            if (ev.isEndElement() && ev.asEndElement().getName().getLocalPart().equals("WorkoutRoute")) break;
            if (!ev.isStartElement()) continue;
            StartElement child = ev.asStartElement();
            String n = child.getName().getLocalPart();
            if ("FileReference".equals(n)) {
                String path = attr(child, new QName("path"));
                if (path != null) route.setGpxFileReference(path);
                skipElement(reader, "FileReference");
            } else {
                skipElement(reader, n);
            }
        }
        return route;
    }

    // ────────────────────────────────────────────────────────────────────
    // <Correlation>
    // ────────────────────────────────────────────────────────────────────

    private HKCorrelation parseCorrelation(XMLEventReader reader, StartElement el) throws XMLStreamException {
        HKCorrelation c = new HKCorrelation();
        c.setUuid(UUID.randomUUID().toString());
        String t = attr(el, Q_TYPE);
        if (t != null && t.startsWith(CORRELATION_TYPE_PREFIX)) {
            c.setCorrelationType(lowerFirst(t.substring(CORRELATION_TYPE_PREFIX.length())));
        } else {
            c.setCorrelationType(t);
        }
        c.setStartDate(parseDate(attr(el, Q_START_DATE)));
        c.setEndDate(parseDate(attr(el, Q_END_DATE)));

        List<HKQuantitySample> objects = new ArrayList<>();
        List<HKMetadata.Entry> metaEntries = new ArrayList<>();
        String sourceName = attr(el, Q_SOURCE_NAME);
        if (sourceName != null) addEntry(metaEntries, "HKSourceName", sourceName);
        while (reader.hasNext()) {
            XMLEvent ev = reader.nextEvent();
            if (ev.isEndElement() && ev.asEndElement().getName().getLocalPart().equals("Correlation")) break;
            if (!ev.isStartElement()) continue;

            StartElement child = ev.asStartElement();
            String childName = child.getName().getLocalPart();
            if ("Record".equals(childName)) {
                String type = attr(child, Q_TYPE);
                if (type != null && type.startsWith(QUANTITY_TYPE_PREFIX)) {
                    objects.add(parseQuantitySample(reader, child, type.substring(QUANTITY_TYPE_PREFIX.length())));
                } else {
                    skipElement(reader, "Record");
                }
            } else if ("MetadataEntry".equals(childName)) {
                String k = attr(child, Q_KEY);
                String v = attr(child, Q_VALUE);
                if (k != null) addEntry(metaEntries, k, v);
                skipElement(reader, "MetadataEntry");
            } else {
                skipElement(reader, childName);
            }
        }
        if (!objects.isEmpty()) c.setObjects(objects);
        if (!metaEntries.isEmpty()) {
            HKMetadata md = new HKMetadata();
            md.setEntry(metaEntries);
            c.setMetadata(md);
        }
        return c;
    }

    // ────────────────────────────────────────────────────────────────────
    // <Me>
    // ────────────────────────────────────────────────────────────────────

    private HKCharacteristic parseMe(StartElement el) {
        HKCharacteristic c = new HKCharacteristic();
        String dob = attr(el, Q_DOB);
        if (dob != null && !dob.isBlank()) {
            try {
                c.setDateOfBirth(LocalDate.parse(dob, ME_DOB_FORMAT));
            } catch (DateTimeParseException ignore) {
                // Apple sometimes emits empty values for un-set characteristics; leave null.
            }
        }
        c.setBiologicalSex(stripPrefix(attr(el, Q_BIOLOGICAL_SEX), "HKBiologicalSex", true));
        c.setBloodType(stripPrefix(attr(el, Q_BLOOD_TYPE), "HKBloodType", true));
        // Fitzpatrick uses Roman numerals (I..VI) — keep verbatim, don't lower-first.
        c.setFitzpatrickSkinType(stripPrefix(attr(el, Q_FITZPATRICK), "HKFitzpatrickSkinType", false));
        c.setWheelchairUse(stripPrefix(attr(el, Q_WHEELCHAIR), "HKWheelchairUse", true));
        return c;
    }

    private static String stripPrefix(String raw, String prefix, boolean lowerFirst) {
        if (raw == null || raw.isBlank()) return null;
        if (raw.startsWith(prefix)) {
            String tail = raw.substring(prefix.length());
            return lowerFirst ? lowerFirst(tail) : tail;
        }
        return raw;
    }

    // ────────────────────────────────────────────────────────────────────
    // <ActivitySummary>
    // ────────────────────────────────────────────────────────────────────

    private HKActivitySummary parseActivitySummary(StartElement el) {
        HKActivitySummary as = new HKActivitySummary();
        String date = attr(el, Q_DATE_COMPONENTS);
        if (date != null && !date.isBlank()) {
            try {
                as.setDate(LocalDate.parse(date, ME_DOB_FORMAT));
            } catch (DateTimeParseException ignore) {
                // unparseable — leave null
            }
        }
        // Move ring → activeEnergyBurned (kcal)
        as.setActiveEnergyBurned(ring(attr(el, Q_AEB), attr(el, Q_AEB_GOAL), attr(el, Q_AEB_UNIT), "kcal"));
        // Exercise ring → exercise minutes
        as.setAppleExerciseTime(ring(attr(el, Q_EXERCISE_TIME), attr(el, Q_EXERCISE_TIME_GOAL), null, "min"));
        // Stand ring → stand hour count
        as.setAppleStandHours(ring(attr(el, Q_STAND_HOURS), attr(el, Q_STAND_HOURS_GOAL), null, "count"));
        return as;
    }

    private static HKActivityRingTotal ring(String currentRaw, String goalRaw, String unitRaw, String defaultUnit) {
        if (currentRaw == null) return null;
        HKActivityRingTotal r = new HKActivityRingTotal();
        r.setCurrent(new BigDecimal(currentRaw));
        if (goalRaw != null) r.setGoal(new BigDecimal(goalRaw));
        r.setUnit(unitRaw == null ? defaultUnit : unitRaw);
        return r;
    }

    // ────────────────────────────────────────────────────────────────────
    // shared helpers
    // ────────────────────────────────────────────────────────────────────

    /**
     * Walk {@code <MetadataEntry>} children of the current element until its
     * close-tag, applying typed-key handling on {@link HKQuantitySample}
     * (motion context, user-entered, device serial) and stashing the rest in
     * the open entry bag of whatever metadata-bearing object we're filling.
     *
     * <p>For non-quantity samples (sleep, generic category) only the open
     * entry bag is populated — typed-key shortcuts only make sense for
     * quantity samples in v0.0.2.
     */
    @SuppressWarnings("unchecked")
    private <T> void readMetadataChildrenInto(
            XMLEventReader reader,
            String parentName,
            String sourceName,
            java.util.function.Supplier<HKMetadata> getter,
            java.util.function.Consumer<HKMetadata> setter,
            HKQuantitySample maybeQuantitySample)
            throws XMLStreamException {
        List<HKMetadata.Entry> entries = new ArrayList<>();
        // The writing app / device (a watch and a ring record the same night separately): kept like
        // <HeartbeatSeries> keeps it, as the HKSourceName metadata entry.
        if (sourceName != null) addEntry(entries, "HKSourceName", sourceName);
        while (reader.hasNext()) {
            XMLEvent ev = reader.nextEvent();
            if (ev.isEndElement() && ev.asEndElement().getName().getLocalPart().equals(parentName)) break;
            if (!ev.isStartElement()) continue;
            StartElement child = ev.asStartElement();
            if ("MetadataEntry".equals(child.getName().getLocalPart())) {
                String k = attr(child, Q_KEY);
                String v = attr(child, Q_VALUE);
                if (k == null) {
                    skipElement(reader, "MetadataEntry");
                    continue;
                }
                if (maybeQuantitySample != null) {
                    applyMetadata(maybeQuantitySample, entries, k, v);
                } else {
                    addEntry(entries, k, v);
                }
                skipElement(reader, "MetadataEntry");
            } else {
                skipElement(reader, child.getName().getLocalPart());
            }
        }
        if (!entries.isEmpty()) {
            HKMetadata md = getter.get();
            if (md == null) {
                md = new HKMetadata();
                setter.accept(md);
            }
            // Keep entries set before the children were read (a generic category's raw value).
            if (md.getEntry() != null) entries.addAll(0, md.getEntry());
            md.setEntry(entries);
        }
    }

    /**
     * {@code <HeartbeatSeries sourceName startDate endDate>} with {@code <MetadataEntry>} and {@code <Beat t gap>}
     * children → {@link HKHeartbeatSeriesSample} (PHR.07). Apple's own export carries beats only lossily, inside
     * heart-rate-variability records; the HelexEMR app writes the HealthKit series exactly in this element: {@code t}
     * is the beat's time since the series start in seconds, {@code gap="1"} marks a beat preceded by a gap in
     * the recording (no interval can be computed across it). A beat without a numeric {@code t} is skipped.
     */
    private HKHeartbeatSeriesSample parseHeartbeatSeries(XMLEventReader reader, StartElement el)
            throws XMLStreamException {
        HKHeartbeatSeriesSample s = new HKHeartbeatSeriesSample();
        s.setUuid(UUID.randomUUID().toString());
        s.setStartDate(parseDate(attr(el, Q_START_DATE)));
        s.setEndDate(parseDate(attr(el, Q_END_DATE)));
        List<HKHeartbeatSeriesSample.Heartbeats> beats = new ArrayList<>();
        List<HKMetadata.Entry> entries = new ArrayList<>();
        String sourceName = attr(el, Q_SOURCE_NAME);
        if (sourceName != null) addEntry(entries, "HKSourceName", sourceName);
        while (reader.hasNext()) {
            XMLEvent ev = reader.nextEvent();
            if (ev.isEndElement() && ev.asEndElement().getName().getLocalPart().equals("HeartbeatSeries")) break;
            if (!ev.isStartElement()) continue;
            StartElement child = ev.asStartElement();
            String name = child.getName().getLocalPart();
            if ("Beat".equals(name)) {
                String t = attr(child, Q_BEAT_TIME);
                try {
                    if (t != null) {
                        beats.add(new HKHeartbeatSeriesSample.Heartbeats()
                                .setTimeSinceSeriesStart(new BigDecimal(t))
                                .setPrecededByGap("1".equals(attr(child, Q_BEAT_GAP))));
                    }
                } catch (NumberFormatException ignore) {
                    // A beat without a numeric time cannot be placed; leave it out.
                }
                skipElement(reader, "Beat");
            } else if ("MetadataEntry".equals(name)) {
                String key = attr(child, Q_KEY);
                if (key != null) addEntry(entries, key, attr(child, Q_VALUE));
                skipElement(reader, "MetadataEntry");
            } else {
                skipElement(reader, name);
            }
        }
        s.setHeartbeats(beats);
        s.setCount(beats.size());
        if (!entries.isEmpty()) {
            HKMetadata md = new HKMetadata();
            md.setEntry(entries);
            s.setMetadata(md);
        }
        return s;
    }

    /** Apply known HKMetadataKey typed shortcuts on a quantity sample. */
    private void applyMetadata(HKQuantitySample s, List<HKMetadata.Entry> entries, String key, String value) {
        switch (key) {
            case "HKMetadataKeyDeviceSerialNumber" -> ensureMetadata(s).setDeviceSerialNumber(value);
            case "HKMetadataKeyHeartRateMotionContext" -> {
                if (value != null) {
                    try {
                        ensureMetadata(s).setHeartRateMotionContext(Integer.parseInt(value));
                    } catch (NumberFormatException ignore) {
                        addEntry(entries, key, value);
                    }
                }
            }
            case "HKMetadataKeyWasUserEntered" ->
                ensureMetadata(s).setWasUserEntered("1".equals(value) || "true".equalsIgnoreCase(value));
            default -> addEntry(entries, key, value);
        }
    }

    private HKMetadata ensureMetadata(HKQuantitySample s) {
        HKMetadata md = s.getMetadata();
        if (md == null) {
            md = new HKMetadata();
            s.setMetadata(md);
        }
        return md;
    }

    private void addEntry(List<HKMetadata.Entry> entries, String key, String value) {
        HKMetadata.Entry e = new HKMetadata.Entry();
        e.setKey(key);
        e.setValue(value == null ? "" : value);
        entries.add(e);
    }

    private void skipElement(XMLEventReader reader, String name) throws XMLStreamException {
        int depth = 1;
        while (reader.hasNext()) {
            XMLEvent ev = reader.nextEvent();
            if (ev.isStartElement()
                    && ev.asStartElement().getName().getLocalPart().equals(name)) {
                depth++;
            } else if (ev.isEndElement()
                    && ev.asEndElement().getName().getLocalPart().equals(name)) {
                depth--;
                if (depth == 0) return;
            }
        }
    }

    /** Like {@link #skipElement} but assumes we've already consumed the
     *  start tag and only need to find the matching end tag. Used for
     *  self-closing-ish elements like {@code <Me/>} and
     *  {@code <ActivitySummary/>}. */
    private void skipToEnd(XMLEventReader reader, String name) throws XMLStreamException {
        while (reader.hasNext()) {
            XMLEvent ev = reader.peek();
            if (ev.isEndElement() && ev.asEndElement().getName().getLocalPart().equals(name)) {
                reader.nextEvent();
                return;
            }
            // If we see an unexpected nested element, skip it; otherwise
            // discard the event.
            ev = reader.nextEvent();
            if (ev.isStartElement()) {
                skipElement(reader, ev.asStartElement().getName().getLocalPart());
            }
        }
    }

    private static String attr(StartElement el, QName name) {
        Attribute a = el.getAttributeByName(name);
        return a == null ? null : a.getValue();
    }

    private static OffsetDateTime parseDate(String raw) {
        if (raw == null || raw.isBlank()) return null;
        try {
            return OffsetDateTime.parse(raw, APPLE_DATE);
        } catch (DateTimeParseException e) {
            throw new RuntimeException("Apple Health XML: bad date '" + raw + "'", e);
        }
    }

    private static String lowerFirst(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toLowerCase(s.charAt(0)) + s.substring(1);
    }
}

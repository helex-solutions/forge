package org.helex.forge.corpus;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

/**
 * The comparison rule the corpus tables rest on. Each case is one clause of flint-server's {@code
 * ResourceJson.difference}, which this is a port of: a table here and a table there mean the same
 * by "came back unchanged" only while the two rules agree.
 */
class JsonDifferenceTest {

    private static JsonNode tree(String json) throws IOException {
        return JsonDifference.tree(json.replace('\'', '"'));
    }

    private static String first(String before, String after) throws IOException {
        return JsonDifference.first(tree(before), tree(after), "Patient");
    }

    private static List<String> all(String before, String after) throws IOException {
        return JsonDifference.all(tree(before), tree(after), "Patient");
    }

    @Test
    void theOrderOfMembersIsNotADifference() throws IOException {
        assertThat(first("{'id':'1','active':true}", "{'active':true,'id':'1'}"))
                .isNull();
        assertThat(all("{'id':'1','active':true}", "{'active':true,'id':'1'}")).isEmpty();
    }

    @Test
    void anElementThatDidNotComeBackIsNamedWithItsPosition() throws IOException {
        String before = "{'name':[{'family':'A'},{'family':'B','nonsense':1}]}";
        String after = "{'name':[{'family':'A'},{'family':'B'}]}";
        assertThat(first(before, after)).isEqualTo("Patient.name[1].nonsense");
        assertThat(all(before, after)).containsExactly("-Patient.name.nonsense");
    }

    @Test
    void lostAddedChangedAndAnotherLengthEachHaveTheirSign() throws IOException {
        String before = "{'a':1,'b':'x','c':[1,2],'d':{'e':true}}";
        String after = "{'b':'y','c':[1],'d':{'e':true,'f':0},'g':null}";
        assertThat(all(before, after))
                .containsExactlyInAnyOrder("-Patient.a", "~Patient.b", "#Patient.c", "+Patient.d.f", "+Patient.g");
    }

    @Test
    void aPathThatDiffersInSeveralPlacesIsNamedOnce() throws IOException {
        String before = "{'name':[{'use':'a'},{'use':'b'}]}";
        String after = "{'name':[{'use':'c'},{'use':'d'}]}";
        assertThat(all(before, after)).containsExactly("~Patient.name.use");
        assertThat(first(before, after)).isEqualTo("Patient.name[0].use");
    }

    @Test
    void aDecimalKeepsItsDigits() throws IOException {
        assertThat(first("{'value':1.00}", "{'value':1.00}")).isNull();
        assertThat(first("{'value':1.00}", "{'value':1.0}")).isEqualTo("Patient.value");
        assertThat(first("{'value':1}", "{'value':1.0}")).isEqualTo("Patient.value");
        assertThat(first("{'value':1e3}", "{'value':1000}")).isEqualTo("Patient.value");
    }

    @Test
    void anIntegerIsNotADecimalThatPrintsAlike() throws IOException {
        assertThat(first("{'value':1e0}", "{'value':1}")).isEqualTo("Patient.value");
        assertThat(first("{'value':15}", "{'value':1.5e1}")).isEqualTo("Patient.value");
        assertThat(first("{'value':1.5e1}", "{'value':1.5e1}")).isNull();
    }

    @Test
    void anElementNamedTwiceIsNotRead() {
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> JsonDifference.tree("{\"a\":1,\"a\":2}"))
                .isInstanceOf(tools.jackson.core.JacksonException.class);
    }

    @Test
    void aNarrativeWithManyEntitiesIsStillRead() throws IOException {
        String many = "&amp;".repeat(120_000);
        String before = "{'text':{'div':'<div xmlns=\\'http://www.w3.org/1999/xhtml\\'><p>" + many + "</p></div>'}}";
        String after = "{'text':{'div':'<div xmlns=\\'http://www.w3.org/1999/xhtml\\'>\\n<p>" + many + "</p></div>'}}";
        assertThat(first(before, after)).isNull();
    }

    @Test
    void aNumberAndItsTextDiffer() throws IOException {
        assertThat(first("{'size':'12'}", "{'size':12}")).isEqualTo("Patient.size");
    }

    @Test
    void nullsAtTheEndOfAListAreNotADifference() throws IOException {
        assertThat(first("{'given':['A','B'],'_given':[{'id':'x'},null]}", "{'given':['A','B'],'_given':[{'id':'x'}]}"))
                .isNull();
        assertThat(first("{'_given':[{'id':'x'}]}", "{'_given':[{'id':'x'},null,null]}"))
                .isNull();
    }

    @Test
    void aNullInsideAListIsOne() throws IOException {
        assertThat(first("{'_given':[null,{'id':'x'}]}", "{'_given':[{'id':'x'}]}"))
                .isEqualTo("Patient._given");
        assertThat(all("{'_given':[null,{'id':'x'}]}", "{'_given':[{'id':'x'}]}"))
                .containsExactly("#Patient._given");
    }

    @Test
    void base64WithOtherLineBreaksIsTheSame() throws IOException {
        assertThat(first("{'data':'QUJD\\nREVG'}", "{'data':'QUJDREVG'}")).isNull();
        assertThat(first("{'data':'QUJDREVG'}", "{'data':'QUJDREVH'}")).isEqualTo("Patient.data");
    }

    @Test
    void textThatOnlyLooksLikeBase64IsCompared() throws IOException {
        // Not whole groups of four, and words with two spaces between them: text, not base64.
        assertThat(first("{'text':'abc def'}", "{'text':'abcdef'}")).isEqualTo("Patient.text");
        assertThat(first("{'text':'abcd  efgh'}", "{'text':'abcdefgh'}")).isEqualTo("Patient.text");
    }

    @Test
    void aNarrativeLaidOutOtherwiseIsTheSame() throws IOException {
        String before = "{'text':{'div':'<div xmlns=\\'http://www.w3.org/1999/xhtml\\'>\\n  <p>Hello&nbsp;there</p>\\n"
                + "  <!-- a comment -->\\n</div>'}}";
        String after = "{'text':{'div':'<div xmlns=\\'http://www.w3.org/1999/xhtml\\'><p>Hello\u00a0there</p></div>'}}";
        assertThat(first(before, after)).isNull();
        assertThat(all(before, after)).isEmpty();
    }

    @Test
    void aNarrativeThatSaysSomethingElseDiffers() throws IOException {
        String before = "{'text':{'div':'<div xmlns=\\'http://www.w3.org/1999/xhtml\\'><p>Hello</p></div>'}}";
        String words = "{'text':{'div':'<div xmlns=\\'http://www.w3.org/1999/xhtml\\'><p>Goodbye</p></div>'}}";
        String attribute =
                "{'text':{'div':'<div xmlns=\\'http://www.w3.org/1999/xhtml\\'><p class=\\'x\\'>Hello</p></div>'}}";
        assertThat(first(before, words)).isEqualTo("Patient.text.div");
        assertThat(all(before, attribute)).containsExactly("~Patient.text.div");
    }

    @Test
    void firstAndAllAgreeOnWhetherThereIsADifference() throws IOException {
        String[][] pairs = {
            {"{'a':[1,2,null]}", "{'a':[1,2]}"},
            {"{'a':[1,2,3]}", "{'a':[1,2]}"},
            {"{'a':{'b':[{'c':1}]}}", "{'a':{'b':[{'c':2}]}}"},
            {"{'a':'x'}", "{'a':['x']}"},
            {"{}", "{}"},
        };
        for (String[] pair : pairs) {
            assertThat(first(pair[0], pair[1]) == null)
                    .as(pair[0] + " against " + pair[1])
                    .isEqualTo(all(pair[0], pair[1]).isEmpty());
        }
    }
}

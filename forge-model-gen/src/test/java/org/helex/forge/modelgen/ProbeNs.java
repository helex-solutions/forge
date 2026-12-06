package org.helex.forge.modelgen;

/**
 * Stands in for a producer namespace constant such as {@code KirstNs.NS}, so the wire tests
 * exercise the constant-reference path rather than only the literal one. The generated record
 * refers to this class by simple name and import, and then has to compile.
 */
public final class ProbeNs {

    public static final String NS = "http://probe.x-road.test";

    private ProbeNs() {}
}

package io.github.dwarakaprasad.kiddos.leakfirst;

import io.github.dwarakaprasad.kiddos.leaksecond.types.internal.Nested;

/** Reaches into a nested internal package of the second feature. */
public record NestedLeak(Nested nested) {}

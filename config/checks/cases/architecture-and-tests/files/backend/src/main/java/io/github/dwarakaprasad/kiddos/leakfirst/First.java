package io.github.dwarakaprasad.kiddos.leakfirst;

import io.github.dwarakaprasad.kiddos.leaksecond.internal.Second;

/** Reaches into the internals of the second feature. */
public record First(Second second) {}

package io.github.dwarakaprasad.kiddos.cyclefirst;

import io.github.dwarakaprasad.kiddos.cyclesecond.Second;

/** Depends on the second feature. */
public record First(Second second) {}

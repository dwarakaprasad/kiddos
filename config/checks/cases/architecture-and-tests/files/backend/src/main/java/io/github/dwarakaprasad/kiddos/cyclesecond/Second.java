package io.github.dwarakaprasad.kiddos.cyclesecond;

import io.github.dwarakaprasad.kiddos.cyclefirst.First;

/** Depends on the first feature. */
public record Second(First first) {}

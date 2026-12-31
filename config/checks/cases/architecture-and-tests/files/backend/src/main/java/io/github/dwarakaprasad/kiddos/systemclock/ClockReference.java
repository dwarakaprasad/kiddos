package io.github.dwarakaprasad.kiddos.systemclock;

import java.time.Instant;
import java.time.InstantSource;
import java.util.function.Supplier;

/** Reads the system clock without calling it directly. */
public record ClockReference(int value) {

  Supplier<Instant> reference() {
    return Instant::now;
  }

  InstantSource source() {
    return InstantSource.system();
  }
}

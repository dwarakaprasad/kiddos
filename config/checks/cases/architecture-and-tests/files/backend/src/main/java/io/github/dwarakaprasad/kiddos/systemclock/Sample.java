package io.github.dwarakaprasad.kiddos.systemclock;

import java.time.Instant;

/** Reads the system clock. */
public record Sample(int value) {

  Instant time() {
    return Instant.now();
  }
}

package io.github.dwarakaprasad.kiddos.unthrown;

/** Creates an exception and forgets to throw it. */
public record Sample(int value) {

  /** Rejects negative values. */
  public Sample {
    if (value < 0) {
      new IllegalArgumentException("negative");
    }
  }
}

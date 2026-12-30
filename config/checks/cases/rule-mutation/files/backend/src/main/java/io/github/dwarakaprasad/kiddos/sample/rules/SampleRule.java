package io.github.dwarakaprasad.kiddos.sample.rules;

/** Decides whether a number is large. */
public record SampleRule(int limit) {

  /** Returns whether the value is above the limit. */
  public boolean isLarge(int value) {
    return value > limit;
  }
}

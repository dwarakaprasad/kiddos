package io.github.dwarakaprasad.kiddos.sample;

/** Hands out its own mutable text. */
public class Sample {

  private final StringBuilder text = new StringBuilder(8);

  /** Returns the text. */
  public StringBuilder getText() {
    return text;
  }
}

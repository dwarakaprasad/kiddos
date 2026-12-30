package io.github.dwarakaprasad.kiddos.nullable;

/** Returns null where a value is promised. */
public record Sample(int value) {

  String name() {
    return null;
  }
}

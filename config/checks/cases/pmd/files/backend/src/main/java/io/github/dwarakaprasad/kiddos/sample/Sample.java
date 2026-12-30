package io.github.dwarakaprasad.kiddos.sample;

/** Prints to the console. */
public record Sample(int value) {

  void print() {
    System.out.println(value);
  }
}

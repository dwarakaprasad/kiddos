package io.github.dwarakaprasad.kiddos.failing;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SampleTest {

  @Test
  void fails() {
    assertThat("actual").isEqualTo("expected");
  }
}

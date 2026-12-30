package io.github.dwarakaprasad.kiddos.sample;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SampleTest {

  @Test
  void totalRuns() {
    assertThat(new Sample(10).total(0, 0, 0)).isEqualTo(10);
  }
}

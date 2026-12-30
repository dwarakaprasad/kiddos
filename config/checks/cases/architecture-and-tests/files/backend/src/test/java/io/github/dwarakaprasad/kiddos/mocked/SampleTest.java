package io.github.dwarakaprasad.kiddos.mocked;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.mock.env.MockEnvironment;

class SampleTest {

  @Test
  void usesMockEnvironment() {
    assertThat(new MockEnvironment().containsProperty("missing")).isFalse();
  }
}

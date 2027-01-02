package io.github.dwarakaprasad.kiddos.application;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.mock.env.MockEnvironment;

class MockedTest {

  @Test
  void usesMockedEnvironment() {
    assertThat(new MockEnvironment().getActiveProfiles()).isEmpty();
  }
}

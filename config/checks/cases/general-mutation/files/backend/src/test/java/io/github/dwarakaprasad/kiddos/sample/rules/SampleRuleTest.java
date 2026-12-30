package io.github.dwarakaprasad.kiddos.sample.rules;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SampleRuleTest {

  @Test
  void largeValueIsLarge() {
    assertThat(new SampleRule(10).isLarge(20)).isTrue();
  }

  @Test
  void smallValueIsNotLarge() {
    assertThat(new SampleRule(10).isLarge(5)).isFalse();
  }

  @Test
  void valueAtTheLimitIsNotLarge() {
    assertThat(new SampleRule(10).isLarge(10)).isFalse();
  }
}

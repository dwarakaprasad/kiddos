package io.github.dwarakaprasad.kiddos.fieldinjection;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
class FieldInjected {

  @Value("${kiddos.version}")
  private String version = "";

  void clear() {
    version = "";
  }

  @Override
  public String toString() {
    return version;
  }
}

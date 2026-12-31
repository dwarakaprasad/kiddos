package io.github.dwarakaprasad.kiddos.methodinjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
class MethodInjected {

  private String version = "";

  @Autowired
  void setVersion(@Value("${kiddos.version}") String version) {
    this.version = version;
  }

  @Override
  public String toString() {
    return version;
  }
}

package io.github.dwarakaprasad.kiddos.fieldinjection;

import jakarta.annotation.Resource;

class ResourceInjected {

  @Resource private String name = "";

  void clear() {
    name = "";
  }

  @Override
  public String toString() {
    return name;
  }
}

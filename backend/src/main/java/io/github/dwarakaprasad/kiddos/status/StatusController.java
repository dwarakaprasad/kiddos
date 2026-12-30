package io.github.dwarakaprasad.kiddos.status;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class StatusController {

  private final Status status;

  StatusController(@Value("${kiddos.version}") String version) {
    this.status = new Status(version);
  }

  @GetMapping("/api/status")
  Status status() {
    return status;
  }
}

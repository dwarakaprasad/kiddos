package io.github.dwarakaprasad.kiddos.status;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class StatusController {

  private final ServerStatus status;

  StatusController(@Value("${kiddos.version}") String version) {
    this.status = new ServerStatus(version);
  }

  @GetMapping("/api/status")
  ServerStatus status() {
    return status;
  }
}

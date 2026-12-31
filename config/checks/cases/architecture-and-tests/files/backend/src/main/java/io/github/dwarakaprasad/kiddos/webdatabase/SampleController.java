package io.github.dwarakaprasad.kiddos.webdatabase;

import java.sql.SQLException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class SampleController {

  @GetMapping("/api/sample")
  String sample(SQLException exception) {
    return exception.getSQLState();
  }
}

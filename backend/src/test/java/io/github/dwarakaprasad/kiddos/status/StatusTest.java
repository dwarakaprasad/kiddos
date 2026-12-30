package io.github.dwarakaprasad.kiddos.status;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.UseMainMethod;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.web.client.RestClient;

@SpringBootTest(
    webEnvironment = WebEnvironment.RANDOM_PORT,
    useMainMethod = UseMainMethod.ALWAYS,
    properties = "kiddos.version=1.2.3")
class StatusTest {

  @LocalServerPort private int port;

  @Test
  void runningServerReportsItsVersion() {
    String body =
        RestClient.create("http://localhost:" + port)
            .get()
            .uri("/api/status")
            .retrieve()
            .body(String.class);

    assertThat(body).isEqualTo("{\"version\":\"1.2.3\"}");
  }
}

package io.github.dwarakaprasad.kiddos.status;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.web.client.RestClient;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class OpenApiTest {

  @LocalServerPort private int port;

  @Test
  void descriptionSaysTheStatusAlwaysHasVersion() {
    String description =
        RestClient.create("http://localhost:" + port)
            .get()
            .uri("/v3/api-docs")
            .retrieve()
            .body(String.class);

    assertThat(description).contains("\"/api/status\"", "\"required\":[\"version\"]");
  }
}

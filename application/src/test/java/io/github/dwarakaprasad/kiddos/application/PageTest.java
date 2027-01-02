package io.github.dwarakaprasad.kiddos.application;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.dwarakaprasad.kiddos.KiddosApplication;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.web.client.RestClient;

@SpringBootTest(classes = KiddosApplication.class, webEnvironment = WebEnvironment.RANDOM_PORT)
class PageTest {

  private static final Pattern SCRIPT = Pattern.compile("src=\"(/assets/[^\"]+\\.js)\"");

  @LocalServerPort private int port;

  @Test
  void serverServesTheBuiltPageAndItsScript() {
    Matcher script = SCRIPT.matcher(read("/"));

    assertThat(script.results().map(match -> read(match.group(1))))
        .singleElement()
        .asString()
        .contains("/api/status");
  }

  private String read(String path) {
    RestClient client = RestClient.create("http://localhost:" + port);
    return Objects.requireNonNull(client.get().uri(path).retrieve().body(String.class));
  }
}

package io.github.dwarakaprasad.kiddos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Starts the Kiddos server. */
@SpringBootApplication
public class KiddosApplication {

  /**
   * Starts the server.
   *
   * @param args Spring Boot command-line options
   */
  public static void main(String[] args) {
    SpringApplication.run(KiddosApplication.class, args);
  }
}

package io.github.dwarakaprasad.kiddos.impure;

import org.springframework.http.HttpStatus;

/** Depends on Spring. */
public record SpringHelper(HttpStatus status) {}

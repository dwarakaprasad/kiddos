package io.github.dwarakaprasad.kiddos.impure.rules;

import org.springframework.http.HttpStatus;

/** A rule that depends on Spring. */
public record SampleRule(HttpStatus status) {}

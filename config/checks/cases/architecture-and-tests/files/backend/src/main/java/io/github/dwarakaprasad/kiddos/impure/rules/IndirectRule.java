package io.github.dwarakaprasad.kiddos.impure.rules;

import io.github.dwarakaprasad.kiddos.impure.SpringHelper;

/** A rule that depends on Spring through another class. */
public record IndirectRule(SpringHelper helper) {}

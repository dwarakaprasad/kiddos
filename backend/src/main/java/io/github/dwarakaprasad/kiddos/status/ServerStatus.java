package io.github.dwarakaprasad.kiddos.status;

/**
 * What the running server reports about itself.
 *
 * @param version the installed version of Kiddos
 */
public record ServerStatus(String version) {}

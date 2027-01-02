package io.github.dwarakaprasad.kiddos.status;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * What the running server reports about itself.
 *
 * @param version the installed version of Kiddos
 */
public record ServerStatus(@Schema(requiredMode = RequiredMode.REQUIRED) String version) {}

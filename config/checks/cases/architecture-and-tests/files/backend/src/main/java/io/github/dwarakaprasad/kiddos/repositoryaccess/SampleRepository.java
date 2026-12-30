package io.github.dwarakaprasad.kiddos.repositoryaccess;

import javax.sql.DataSource;

/** Reads the database. */
@FunctionalInterface
public interface SampleRepository {

  /** Returns the database. */
  DataSource source();
}

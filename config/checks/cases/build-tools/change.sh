# Run from the root of a copy of the project.
perl -0pi -e 's#(maven-site-plugin</artifactId>)\s*<version>.*?</version>#$1#; s#\[25,26\)#[26,27)#' pom.xml

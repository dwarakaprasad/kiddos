# Run from the root of a copy of the project. Renames a value in the backend only.
perl -pi -e 's/\bString version\b/String installed/; s/\@param version/\@param installed/' backend/src/main/java/io/github/dwarakaprasad/kiddos/status/ServerStatus.java

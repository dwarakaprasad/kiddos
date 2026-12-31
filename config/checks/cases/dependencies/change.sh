# Run from the root of a copy of the project.
perl -0pi -e 's#<exclusions>.*?</exclusions>##s' backend/pom.xml
perl -0pi -e 's#(<artifactId>)archunit-junit6(</artifactId>)#$1archunit-junit6$2<version>[1.4,2)</version>#' backend/pom.xml

# Run from the root of a copy of the project. Leaves the built frontend out of the application.
perl -0pi -e 's#    <dependency>\s*<groupId>[^<]*</groupId>\s*<artifactId>kiddos-frontend.*?</dependency>\n##s' application/pom.xml

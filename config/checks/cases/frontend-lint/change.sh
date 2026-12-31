# Run from the root of a copy of the project. Type errors would stop the build before ESLint.
perl -pi -e 's/"types": "tsc"/"types": "true"/' frontend/package.json

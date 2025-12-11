#!/bin/bash

set -e

echo "Kompileerin..."
javac -encoding UTF-8 -d out src/ee/cypher/util/*.java src/ee/cypher/cipher/*.java src/ee/cypher/ui/*.java src/ee/cypher/*.java

echo "Kompileerin teste..."
javac -encoding UTF-8 -cp "out:junit-platform-console-standalone.jar" -d out test/ee/cypher/cipher/*.java

echo "Käivitan teste..."
java -jar junit-platform-console-standalone.jar --class-path out --scan-class-path




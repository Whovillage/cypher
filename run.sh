#!/bin/bash

set -e

echo "Kompileerin..."
javac -encoding UTF-8 -d out src/ee/cypher/util/*.java src/ee/cypher/cipher/*.java src/ee/cypher/ui/*.java src/ee/cypher/*.java

echo "Käivitan..."
java -cp out ee.cypher.Main




#!/usr/bin/env bash

# This script runs all unit tests in the project (domain and infrastructure).

echo "Starting tests..."
./gradlew test
echo "Tests finished."

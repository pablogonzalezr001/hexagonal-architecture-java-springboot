#!/usr/bin/env bash

# This script runs the Spring Boot application using the :infrastructure module.

echo "Building Hexagonal Architecture Spring Boot Project..."
./gradlew :infrastructure:clean :infrastructure:build
echo "Build finished."

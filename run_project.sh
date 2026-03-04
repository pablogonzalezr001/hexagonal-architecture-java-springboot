#!/usr/bin/env bash

# This script runs the Spring Boot application using the :infrastructure module.

echo "Starting Hexagonal Architecture Spring Boot Project..."
./gradlew :infrastructure:bootRun

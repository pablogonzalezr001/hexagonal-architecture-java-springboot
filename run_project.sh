#!/usr/bin/env bash

PORT=1977

echo "Checking if port $PORT is in use..."

# Detect PID using the port
PID=$(lsof -ti tcp:$PORT)

if [ -n "$PID" ]; then
  echo "Port $PORT is in use by PID $PID"
  echo "Killing process..."

  kill -9 $PID

  # Wait until port is free
  while lsof -ti tcp:$PORT >/dev/null; do
    sleep 1
  done

  echo "Port $PORT is now free."
else
  echo "Port $PORT is available."
fi

echo "Starting Hexagonal Architecture Spring Boot Project..."
./gradlew :infrastructure:bootRun


# syntax=docker/dockerfile:1

# ---------------------------------------------------------------------------
# java-dsa-lab: a hermetic, reproducible build-and-test environment.
#
# This repository is a library with no runnable application, so the image's
# job is verification, not serving traffic:
#
#   docker build -t java-dsa-lab .        # builds and runs ./mvnw verify
#   docker run --rm java-dsa-lab          # re-runs the tests offline
#
# Export the jar without running anything:
#
#   docker build --target artifact --output type=local,dest=dist .
#
# The base image uses a moving tag; Dependabot (docker ecosystem) proposes
# updates. For fully reproducible builds, pin it to a digest.
# ---------------------------------------------------------------------------

FROM eclipse-temurin:21-jdk-noble AS build

# Run as an unprivileged user.
RUN useradd --create-home --uid 10001 dsa
USER dsa
WORKDIR /home/dsa/workspace

# 1. Dependency layer: re-used until pom.xml or the wrapper config changes.
COPY --chown=dsa:dsa mvnw pom.xml ./
COPY --chown=dsa:dsa .mvn .mvn
RUN ./mvnw -B -ntp dependency:go-offline

# 2. Sources, then the real gate: compile with -Xlint:all and run all tests.
COPY --chown=dsa:dsa src src
RUN ./mvnw -B -ntp verify

# Optional target: just the built jar, for `--output` exports.
FROM scratch AS artifact
COPY --from=build /home/dsa/workspace/target/java-dsa-lab-*.jar /

# Default target (must stay last): the verified build environment.
# `docker run` re-runs the tests offline using the dependencies cached above.
FROM build AS test
CMD ["./mvnw", "-B", "-ntp", "-o", "verify"]

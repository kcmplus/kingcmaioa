FROM node:22-bookworm-slim AS node
FROM maven:3.9-eclipse-temurin-21-noble
COPY --from=node /usr/local/ /usr/local/
RUN apt-get update && apt-get install -y --no-install-recommends python3 git \
    && rm -rf /var/lib/apt/lists/*

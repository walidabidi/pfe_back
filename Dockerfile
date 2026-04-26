# ============================================================
# Stage 1 — Build
# ============================================================
FROM maven:3.8.4-openjdk-11-slim AS builder

WORKDIR /app

# Copy pom.xml and download dependencies first (cache layer)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source and build
COPY src ./src
RUN mvn clean package -DskipTests -B

# ============================================================
# Stage 2 — Runtime
# ============================================================
FROM eclipse-temurin:11-jre-jammy

WORKDIR /app

# Add wait-for-it to handle MySQL startup delay
RUN apt-get update && apt-get install -y wget && \
    wget -qO /usr/local/bin/wait-for-it.sh \
      https://raw.githubusercontent.com/vishnubob/wait-for-it/master/wait-for-it.sh && \
    chmod +x /usr/local/bin/wait-for-it.sh && \
    apt-get clean && rm -rf /var/lib/apt/lists/*

COPY --from=builder /app/target/Assurance-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8090

ENTRYPOINT ["java", "-jar", "app.jar"]

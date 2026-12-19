# ==============================================================================
# Multi-Stage Dockerfile for RK & Jaiswal Fruit and Company
# Optimized for Render.com / Railway / Koyeb Free Tiers (512MB RAM)
# ==============================================================================

# Stage 1: Build JAR using Eclipse Temurin 21
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copy POM for dependency caching
COPY pom.xml .
RUN mvn dependency:go-offline -B || true

# Copy source and build executable JAR
COPY src src
RUN mvn clean package -DskipTests

# Stage 2: Lightweight JRE 21 Runtime
FROM eclipse-temurin:21-jre
WORKDIR /app

# Copy packaged JAR
COPY --from=build /app/target/*.jar app.jar

# Cloud port configuration (Render automatically injects $PORT)
ENV PORT=8083
EXPOSE 8083

# JVM Memory Tuning for 512MB Free Tier
ENTRYPOINT ["sh", "-c", "java -XX:+UseSerialGC -Xmx384m -Dserver.port=${PORT} -jar app.jar"]

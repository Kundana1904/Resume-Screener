# Multi-stage Dockerfile for Spring Boot 3 Backend
# Stage 1: Build JAR using Maven & JDK 21
FROM maven:3.9.6-eclipse-temurin-21-alpine AS builder
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Minimal Runtime using JRE 21
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar

# Render injects PORT at runtime; default to 8080 for local Docker runs
EXPOSE 8080
ENV PORT=8080

# Activate the 'prod' profile so application-prod.yml is used on Render
# (PostgreSQL, no H2 console). PORT env var from Render is picked up by
# server.port: ${PORT:8080} in application.yml / application-prod.yml.
ENTRYPOINT ["java", \
            "-Dserver.port=${PORT}", \
            "-Dspring.profiles.active=prod", \
            "-jar", "app.jar"]

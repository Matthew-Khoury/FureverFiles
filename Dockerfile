# ---- Build stage ----
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copy Maven wrapper / config
COPY pom.xml .
COPY mvnw mvnw
COPY .mvn .mvn

RUN chmod +x mvnw

# Pre-download dependencies (optional but faster builds)
RUN ./mvnw dependency:go-offline

# Copy source and build the jar
COPY src src
RUN ./mvnw clean package -DskipTests

# ---- Runtime stage ----
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copy the built jar from the build stage
COPY --from=build /app/target/*.jar app.jar

# Render uses PORT env var; Spring should read it via application.properties
ENV PORT=8080
EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]

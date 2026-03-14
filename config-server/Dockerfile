# Stage 1: Build with Gradle + JDK 21
FROM gradle:8.5-jdk21 AS builder
WORKDIR /app

# Copy build files
COPY build.gradle ./
COPY settings.gradle ./
COPY src ./src

# Build the JAR, skip tests
RUN gradle build --no-daemon -x test

# Stage 2: Lightweight runtime image
FROM eclipse-temurin:21-jdk
WORKDIR /app

# Copy the built JAR from builder stage
COPY --from=builder /app/build/libs/*.jar app.jar

# Expose config server port
EXPOSE 8888

# Run the config server
ENTRYPOINT ["java", "-jar", "app.jar"]

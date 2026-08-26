# Stage 1: Build the application using a Maven image with JDK 23
FROM maven:3.9-eclipse-temurin-23 AS build
WORKDIR /app

# Copy the pom.xml and download dependencies (caches them for faster builds)
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy your source code and build the .jar file
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Create a lightweight image to actually run the app with JRE 23
FROM eclipse-temurin:23-jre-alpine
WORKDIR /app

# Copy the built .jar file from the first stage
COPY --from=build /app/target/*.jar app.jar

# Expose the standard Spring Boot port
EXPOSE 8080

# Command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
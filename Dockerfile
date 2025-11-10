# Use OpenJDK as base image
FROM eclipse-temurin:21-jdk AS build

# Copy the jar from Gradle build
ARG JAR_FILE=build/libs/*.jar
COPY ${JAR_FILE} app.jar

# Run the jar
ENTRYPOINT ["java","-jar","/app.jar"]

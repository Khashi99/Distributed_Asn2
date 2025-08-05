# Use a JDK base image
FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy the built jar (will come from Maven build)
COPY target/*.jar app.jar

# Expose the port
EXPOSE 8100

# Run the app
ENTRYPOINT ["java", "-jar", "app.jar"]

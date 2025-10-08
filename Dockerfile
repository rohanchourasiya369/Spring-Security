# Use JDK 21 Alpine image
FROM eclipse-temurin:21-jdk-alpine

# Set working directory
WORKDIR /app

# Copy JAR built by Maven
COPY target/library-api.jar library-api.jar

# Expose port
EXPOSE 8080

# Run the JAR
CMD ["java","-jar","library-api.jar"]

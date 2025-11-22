# 1. Use Java 17 base image
FROM eclipse-temurin:17-jdk

# 2. Set working directory inside container
WORKDIR /app

# 3. Copy your Spring Boot jar into Docker image
COPY target/varshithfirstdockerimage.jar varshithfirstdockerimage.jar

# 4. Expose port 9090 (your application port)
EXPOSE 9090

# 5. Run your Spring Boot application
ENTRYPOINT ["java", "-jar", "varshithfirstdockerimage.jar"]

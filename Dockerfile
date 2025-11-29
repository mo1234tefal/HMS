# ------------------ STAGE 1: Build the Application ------------------
# Use a Maven/JDK image to build the project
FROM maven:3.9.5-amazoncorretto-21 AS build

# Set the working directory inside the container
WORKDIR /app

# Copy the Maven project file (pom.xml)
COPY pom.xml .

# Download dependencies (to speed up future builds if pom.xml doesn't change)
RUN mvn dependency:go-offline

# Copy the rest of the application source code
COPY src ./src

# Package the application, skipping tests
RUN mvn clean install -DskipTests

# ------------------ STAGE 2: Create the Final Image ------------------
# Use a minimal JRE image for the final, smaller runtime environment
FROM eclipse-temurin:21-jre-alpine

# Set the working directory
WORKDIR /app

# Copy the built JAR file from the build stage (replace '*.jar' if you know the exact name)
COPY --from=build /app/target/*.jar app.jar

# Define the container port
EXPOSE 8080

# Command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
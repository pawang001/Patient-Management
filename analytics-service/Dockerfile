# --- Stage 1: Build the application using Maven ---
FROM eclipse-temurin:21-jdk-jammy AS builder
WORKDIR /app
COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN ./mvnw dependency:go-offline
COPY src ./src
RUN ./mvnw clean package -DskipTests

# --- Stage 2: Create the final, lean production image ---
FROM eclipse-temurin:21-jre-jammy As runner
WORKDIR /app
ARG JAR_FILE=/app/target/*.jar
COPY --from=builder ${JAR_FILE} app.jar
# EXPOSE the port the service runs on inside the container
EXPOSE 4002
ENTRYPOINT ["java", "-jar", "app.jar"]

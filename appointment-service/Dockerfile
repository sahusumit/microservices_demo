# Build stage
FROM maven:3.9.8-eclipse-temurin-17 AS appointment_service_build
WORKDIR /build
COPY .. .
WORKDIR /build/appointment-service
RUN mvn -q -DskipTests clean package

# Run stage
FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY --from=appointment_service_build /build/appointment-service/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","app.jar"]

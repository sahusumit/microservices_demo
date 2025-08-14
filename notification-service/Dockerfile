# Build stage
FROM maven:3.9.8-eclipse-temurin-17 AS notification_service_build
WORKDIR /build
COPY .. .
WORKDIR /build/notification-service
RUN mvn -q -DskipTests clean package

# Run stage
FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY --from=notification_service_build /build/notification-service/target/*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java","-jar","app.jar"]

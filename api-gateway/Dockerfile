# Build stage
FROM maven:3.9.8-eclipse-temurin-17 AS api_gateway_build
WORKDIR /build
COPY . .
WORKDIR /build/api-gateway
RUN mvn -q -DskipTests clean package

# Run stage
FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY --from=api_gateway_build /build/api-gateway/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]

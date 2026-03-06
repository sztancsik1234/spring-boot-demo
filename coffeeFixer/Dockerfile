# Build stage
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /coffeeFixer

# Copy files needed for dependency resolution first (better layer caching)
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .

# Pre-fetch dependencies
RUN mvn -B -ntp dependency:go-offline

# Copy source and build
COPY src src
RUN mvn -B -ntp clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /coffeeFixer

# Optional: run as non-root user
RUN addgroup --system spring && adduser --system --ingroup spring spring
USER spring:spring

# Copy built artifact
COPY --from=build /coffeeFixer/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/coffeeFixer/app.jar"]

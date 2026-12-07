# Build the Spring Boot application with the Java version required by pom.xml.
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package -DskipTests

# Run the packaged application on Java 21.
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/employee-management-system.jar app.jar
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-8080} -jar /app/app.jar"]

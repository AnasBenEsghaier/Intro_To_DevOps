FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/*.jar app.jar 
expose 8080
entrypoint ["java", "-jar", "app.jar"]

FROM openjdk:21-slim

WORKDIR /app

COPY statistics-service/target/statistics-service-0.0.1-SNAPSHOT.jar statistics-service.jar

EXPOSE 8004

ENTRYPOINT ["java", "-jar", "statistics-service.jar"]

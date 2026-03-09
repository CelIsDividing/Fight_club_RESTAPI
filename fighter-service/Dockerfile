FROM openjdk:21-slim

WORKDIR /app

COPY fighter-service/target/fighter-service-0.0.1-SNAPSHOT.jar fighter-service.jar

EXPOSE 8001

ENTRYPOINT ["java", "-jar", "fighter-service.jar"]

FROM openjdk:21-slim

WORKDIR /app

COPY tournament-service/target/tournament-service-0.0.1-SNAPSHOT.jar tournament-service.jar

EXPOSE 8003

ENTRYPOINT ["java", "-jar", "tournament-service.jar"]

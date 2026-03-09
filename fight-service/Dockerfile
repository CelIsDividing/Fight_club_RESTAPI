FROM openjdk:21-slim

WORKDIR /app

COPY fight-service/target/fight-service-0.0.1-SNAPSHOT.jar fight-service.jar

EXPOSE 8002

ENTRYPOINT ["java", "-jar", "fight-service.jar"]

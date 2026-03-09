FROM openjdk:21-slim

WORKDIR /app

COPY eureka-server/target/eureka-server-0.0.1-SNAPSHOT.jar eureka-server.jar

EXPOSE 8761

ENTRYPOINT ["java", "-jar", "eureka-server.jar"]

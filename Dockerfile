FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

COPY target/event-app-0.0.1-SNAPSHOT.jar app.jar

# expose correct port
EXPOSE 8082

ENTRYPOINT ["java","-jar","app.jar"]
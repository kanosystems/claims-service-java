FROM openjdk:8-jdk
WORKDIR /app
COPY target/claims-service-1.0.0.jar app.jar
USER root
ENTRYPOINT ["java", "-jar", "app.jar"]

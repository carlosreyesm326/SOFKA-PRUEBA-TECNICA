FROM eclipse-temurin:17-jdk-alpine
LABEL authors="Carlos Reyes"

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 8080
ENV SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/postgres
ENV SPRING_DATASOURCE_USERNAME=root
ENV SPRING_DATASOURCE_PASSWORD=sofka123

ENTRYPOINT ["java","-jar","app.jar"]

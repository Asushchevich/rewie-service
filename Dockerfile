FROM openjdk:17.0.2-slim-bullseye

# EXPOSE 9898

COPY /review-service-src/target/*.jar app.jar

ENTRYPOINT [ "java", "-jar", "/app.jar" ]
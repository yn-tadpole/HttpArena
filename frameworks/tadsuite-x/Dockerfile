FROM eclipse-temurin:25 AS runtime

WORKDIR /app

COPY ./build/libs/tadsuite-x-benchmark-1.0.0.jar app.jar

EXPOSE 8080
EXPOSE 8443

ENTRYPOINT ["java", "-jar", "app.jar"]

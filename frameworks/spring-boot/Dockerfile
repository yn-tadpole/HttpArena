#FROM eclipse-temurin:25 AS build
#
#WORKDIR /app
#
#COPY pom.xml .
#COPY mvnw .
#COPY .mvn/ .mvn/
#
#RUN ./mvnw dependency:go-offline --batch-mode
#
#COPY src/ src/
#
#RUN ./mvnw clean package -DskipTests --batch-mode

#FROM eclipse-temurin:25-jre AS runtime
FROM eclipse-temurin:25-jre

WORKDIR /app

COPY /data /app/data

#COPY --from=build /app/target/*.jar app.jar
COPY target/*.jar app.jar

EXPOSE 8080
EXPOSE 8443
ENTRYPOINT ["java", "-jar", "app.jar"]

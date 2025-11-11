# build stage
FROM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /app 
COPY pom.xml .
RUN mvn -q -e -DskipTests dependency:go-offline
COPY src ./src
RUN mvn -q -e -DskipTests package


# runtime stage
FROM eclipse-temurin:21-jre
# ENV APP_HOME=/opt/app
# WORKDIR ${APP_HOME}
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8080
ENV JAVA_OPTS=""
ENTRYPOINT  ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]


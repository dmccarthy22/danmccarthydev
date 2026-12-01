# Multi-stage Dockerfile: Build with Gradle & OpenJDK 25, then run on minimal JRE 25
FROM gradle:jdk25 AS builder
WORKDIR /home/gradle/project
COPY --chown=gradle:gradle . .
RUN ./gradlew build -x test --no-daemon

FROM eclipse-temurin:25-jre
WORKDIR /home/app
COPY --from=builder /home/gradle/project/build/libs/*-all.jar /home/app/application.jar
EXPOSE 8080
ENV MICRONAUT_ENVIRONMENTS=prod
ENTRYPOINT ["java", "-Dmicronaut.environments=prod", "-jar", "/home/app/application.jar"]

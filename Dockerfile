FROM maven:3.9-eclipse-temurin-24 AS build

WORKDIR /workspace

COPY pom.xml .
RUN mvn -B -DskipTests dependency:go-offline

COPY src src
RUN mvn -B -DskipTests package

FROM eclipse-temurin:24-jre

WORKDIR /app

COPY --from=build /workspace/target/*.war /app/app.war

EXPOSE 8080

ENTRYPOINT ["sh", "-c", "java ${JAVA_OPTS:-} -jar /app/app.war"]

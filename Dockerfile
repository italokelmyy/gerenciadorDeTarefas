
FROM maven:3.9.8-eclipse-temurin-21 AS builder

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src ./src

RUN mvn package -Dmaven.test.skip=true

FROM eclipse-temurin:21-jre

RUN apt-get update && apt-get install -y --no-install-recommends curl && rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY --from=builder /app/target/gerenciadorDeTarefas-0.0.1-SNAPSHOT.jar app.jar

RUN adduser --system --group spring

USER spring:spring

HEALTHCHECK --interval=30s --timeout=5s --start-period=30s \
  CMD curl -fk https://localhost:8443/actuator/health || exit 1


EXPOSE 8443

ENTRYPOINT ["java", "-jar", "app.jar"]

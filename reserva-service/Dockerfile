# ---- Etapa de construccion ----
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY . .
RUN mvn -q -pl reserva-service -DskipTests clean package

# ---- Etapa de ejecucion ----
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /workspace/reserva-service/target/*.jar app.jar
EXPOSE 8084
ENTRYPOINT ["java", "-jar", "app.jar"]

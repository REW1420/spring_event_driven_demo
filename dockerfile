# ==============================
# Etapa 1: construir la app
# ==============================
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Copiar los archivos de proyecto y compilar
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# ==============================
# Etapa 2: imagen final
# ==============================
FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app

# Copiar el JAR generado desde la etapa anterior
COPY --from=build /app/target/*.jar app.jar

# Exponer el puerto donde corre Spring Boot
EXPOSE 8080

# Comando para ejecutar la app
ENTRYPOINT ["java", "-jar", "app.jar"]

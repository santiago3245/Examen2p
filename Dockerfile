# Multi-stage build para AndesFin Microservice
# Etapa 1: Build
FROM maven:3.9.5-eclipse-temurin-17 AS builder

WORKDIR /app

# Copiar archivos de configuración del proyecto
COPY pom.xml .
COPY src ./src

# Compilar y empaquetar la aplicación
RUN mvn clean package -DskipTests

# Etapa 2: Runtime
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# Copiar el JAR compilado desde la etapa anterior
COPY --from=builder /app/target/andesfin-microservice-1.0.0.jar app.jar

# Exponer puerto
EXPOSE 8080

# Healthcheck
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
    CMD java -cp /app/app.jar org.springframework.boot.loader.PropertiesLauncher || exit 1

# Variables de entorno
ENV SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/andesfin \
    SPRING_DATASOURCE_USERNAME=root \
    SPRING_DATASOURCE_PASSWORD=rootpassword \
    JAVA_OPTS="-Xmx512m -Xms256m"

# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]

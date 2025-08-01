# ============================
# Etapa 1: Build da aplicação (Java 21)
# ============================
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# ============================
# Etapa 2: Execução da aplicação (Java 21)
# ============================
FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app

# Copia o JAR gerado da etapa de build
COPY --from=build /app/target/*.jar app.jar

# Porta dinâmica exigida pelo Render (usa ${PORT} ou 8099 localmente)
ENV PORT=8099
EXPOSE 8099

# Comando de inicialização
ENTRYPOINT ["java", "-jar", "app.jar"]


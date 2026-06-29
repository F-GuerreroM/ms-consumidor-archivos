# Usamos Java 21
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Copiamos el archivo .jar compilado
COPY target/*.jar app.jar

# Exponemos el puerto de este MS (asegúrate de que coincida con tu application.properties)
EXPOSE 8084

# Ejecutamos
ENTRYPOINT ["java", "-jar", "app.jar"]
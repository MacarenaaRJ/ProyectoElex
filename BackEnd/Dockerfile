FROM openjdk:17-jdk-alpine

# Instalar el cliente de MySQL
RUN apk add --no-cache mysql-client

# Define el argumento JAR_FILE
ARG JAR_FILE=target/*.jar

# Copia el JAR de la aplicación al contenedor
COPY ${JAR_FILE} app.jar

# Copia el script de espera al contenedor
COPY wait-for-mysql.sh /wait-for-mysql.sh

# Da permisos de ejecución al script de espera
RUN chmod +x /wait-for-mysql.sh

# Define el comando de inicio de la aplicación
CMD ["sh", "-c", "/wait-for-mysql.sh && java -jar /app.jar"]

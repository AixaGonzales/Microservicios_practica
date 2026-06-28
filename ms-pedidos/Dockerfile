FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/ms-pedidos-*.jar app.jar
EXPOSE 8080 8082
ENTRYPOINT ["java", "-jar", "app.jar"]

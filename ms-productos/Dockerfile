FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/ms-productos-*.jar app.jar
EXPOSE 8081 8083
ENTRYPOINT ["java", "-jar", "app.jar"]

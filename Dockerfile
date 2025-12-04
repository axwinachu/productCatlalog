FROM openjdk:22-jdk
WORKDIR /app
COPY target/productcatlog.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]


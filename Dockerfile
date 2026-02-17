FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY . .
RUN chmod +x mvnw
RUN ./mvnw clean package -DskipTests

# Pass environment variables into the JVM
CMD ["java", "-DGIT_USERNAME=${GIT_USERNAME}", "-DGIT_PASSWORD=${GIT_PASSWORD}", "-jar", "target/ConfigServer-0.0.1-SNAPSHOT.jar"]

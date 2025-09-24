# STAGE 1: Build the application using gradle
FROM gradle:jdk21 AS build
WORKDIR /home/gradle/src
COPY . .
RUN ./gradlew :app-service:bootJar --no-daemon

# STAGE 2: Create the runtime image
FROM eclipse-temurin:21-jdk-alpine
VOLUME /tmp

# Create a non-root user
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# Copy the jar from the build stage
COPY --from=build /home/gradle/src/applications/app-service/build/libs/*.jar Reports.jar

ENV JAVA_OPTS=" -XX:+UseContainerSupport -XX:MaxRAMPercentage=70 -Djava.security.egd=file:/dev/./urandom"
USER appuser
ENTRYPOINT [ "sh", "-c", "java $JAVA_OPTS  -jar Reports.jar" ]
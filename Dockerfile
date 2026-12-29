FROM maven:3-eclipse-temurin-8 AS build

WORKDIR /build
COPY pom.xml ./
RUN mvn -B -ntp dependency:go-offline
COPY src/ ./src/
COPY WebContent/ ./WebContent/
# Without a build time, every file in the WAR is dated 1980. Tomcat makes ETags from
# size and date, so browsers would keep an old file when a new one has the same size.
RUN mvn -B -ntp package -DskipTests -Dproject.build.outputTimestamp=$(date +%s)

FROM eclipse-temurin:8-jre-alpine

RUN addgroup -S reversi && adduser -S -G reversi reversi \
    && mkdir -p /app/work \
    && chown reversi:reversi /app /app/work
WORKDIR /app/work
COPY --from=build --chown=reversi:reversi /build/target/dependency/webapp-runner.jar /app/webapp-runner.jar
COPY --from=build --chown=reversi:reversi /build/target/*.war /app/app.war
USER reversi
ENV PORT=8080
EXPOSE 8080
CMD ["sh", "-c", "exec java -XX:MaxRAMPercentage=70.0 -XX:+UseSerialGC -jar /app/webapp-runner.jar --port \"$PORT\" /app/app.war"]

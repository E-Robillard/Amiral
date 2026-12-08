FROM maven:4.0.0-rc-7-eclipse-temurin-25 AS builder
WORKDIR /builder

COPY pom.xml .
COPY api/pom.xml api/
COPY bll/pom.xml bll/
COPY dal/pom.xml dal/
COPY dl/pom.xml dl/
RUN mvn -B -pl api -am dependency:go-offline

COPY api/src api/src
COPY bll/src bll/src
COPY dal/src dal/src
COPY dl/src dl/src
RUN mvn -B -pl api -am package -DskipTests

RUN ls -la api/target/*.jar
#RUN --mount=type=cache,target=/root/.m2 mvn clean package -DskipTests



FROM eclipse-temurin:25-jre
WORKDIR /application

RUN useradd -r -u 1001 spring
USER spring

COPY --from=builder /builder/api/target/*.jar application.jar

ENTRYPOINT ["java", "-jar", "application.jar"]
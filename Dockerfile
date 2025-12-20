FROM amazoncorretto:17-alpine as builder
COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN ./mvnw dependency:go-offline
COPY src ./src
RUN ./mvnw clean package -DskipTests


FROM amazoncorretto:17-alpine
COPY --from=builder target/*.jar api.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/api.jar"]
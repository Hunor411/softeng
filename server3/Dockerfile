FROM gradle:8.10.0-jdk21-jammy AS build-env

WORKDIR /src/

COPY . ./

RUN gradle --no-daemon bootJar

FROM eclipse-temurin:21-jre-alpine

WORKDIR /usr/app

COPY --from=build-env /src/build/libs/server3.jar ./

CMD java -jar server3.jar
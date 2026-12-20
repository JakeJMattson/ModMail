FROM gradle:9.9.4-jdk17 AS build
COPY --chown=gradle:gradle . /home/gradle/src
WORKDIR /home/gradle/src
RUN gradle shadowJar --no-daemon

FROM eclipse-temurin:17-jre
RUN mkdir /home/app
ENV HOME=/home/app
WORKDIR $HOME
RUN mkdir /data/

COPY --from=build /home/gradle/src/build/libs/*.jar $HOME/modmail.jar

ENTRYPOINT [ "java", "-jar", "modmail.jar" ]

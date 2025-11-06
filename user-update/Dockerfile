FROM openjdk:17

WORKDIR /app/user-update/

COPY target/user-update*.jar /app/user-update/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar --spring.profiles.active=docker" ]
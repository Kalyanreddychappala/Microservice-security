FROM openjdk:17

WORKDIR /app/user-single-record/

COPY target/user-read-single-record*.jar /app/user-single-record/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar --spring.profiles.active=docker" ]
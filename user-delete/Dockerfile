 FROM openjdk:17

WORKDIR /app/user-delete/

COPY target/user-delete*.jar /app/user-delete/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar --spring.profiles.active=docker" ]
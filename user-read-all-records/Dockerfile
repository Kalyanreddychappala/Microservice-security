FROM openjdk:17

WORKDIR /app/user-all-records/

COPY target/user-read-all-records*.jar /app/user-all-records/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar --spring.profiles.active=docker" ]
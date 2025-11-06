FROM openjdk:17

WORKDIR /app/user-register/

COPY  target/user-registration*.jar /app/user-register/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar --spring.profiles.active=docker" ]
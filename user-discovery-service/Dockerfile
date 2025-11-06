FROM openjdk:17

WORKDIR /app/discovery-service/

COPY  target/user-discovery-service*.jar /app/discovery-service/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar" ]
FROM openjdk:17

WORKDIR /app/apigw/

COPY  target/User-Api-GW*.jar /app/apigw/application1.jar

ENTRYPOINT [ "sh","-c","java -jar application1.jar --spring.profiles.active=docker" ]
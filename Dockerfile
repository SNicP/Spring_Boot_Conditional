FROM openjdk:24-jdk-slim

EXPOSE 8081

ENV netology.profile.dev=false

ADD target/Spring_Boot_Conditional-0.0.1-SNAPSHOT.jar prodapp.jar

CMD ["java", "-jar", "/prodapp.jar"]
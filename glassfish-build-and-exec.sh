#!/bin/zsh

mvn clean package embedded-glassfish:run

# mvn clean package && java -jar /usr/local/bin/glassfish-embedded/glassfish-embedded-all-9.0.0-M4.jar target/jnosql-rest-glassfish.war

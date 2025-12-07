# Use Java 8 with Tomcat
FROM tomcat:9-jre8

# Install Maven
RUN apt-get update && apt-get install -y maven

# Set working directory
WORKDIR /app

# Copy Maven project files
COPY pom.xml .
COPY src ./src

# Copy webapp files
COPY src/main/webapp ./src/main/webapp

# Build the application
RUN mvn clean package -DskipTests

# Copy WAR file to Tomcat webapps
RUN cp target/*.war /usr/local/tomcat/webapps/ROOT.war

# Expose port
EXPOSE 8080

# Start Tomcat
CMD ["catalina.sh", "run"]
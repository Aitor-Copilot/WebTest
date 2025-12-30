# Struts 2 Hello World Project

A simple "Hello World" web application using Java, Struts 2, and Tomcat 11.

## Prerequisites

- Java 17 or higher
- Apache Maven 3.6+
- Apache Tomcat 11

## Project Structure

```
WebTest/
├── pom.xml                          # Maven configuration
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── example/
│       │           └── action/
│       │               └── HelloWorldAction.java
│       ├── resources/
│       │   └── struts.xml           # Struts 2 configuration
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml          # Web application configuration
│           ├── index.jsp            # Home page
│           └── hello.jsp            # Hello World page
└── README.md
```

## Building the Project

1. Open a terminal in the project root directory.

2. Build the project using Maven:
   ```bash
   mvn clean package
   ```

   This will create a WAR file in the `target/` directory: `WebTest-0.0.1-SNAPSHOT.war`

## Deploying to Tomcat 11

### Option 1: Copy WAR file to Tomcat

1. Copy the generated WAR file to Tomcat's `webapps` directory:
   ```bash
   copy target\WebTest-0.0.1-SNAPSHOT.war C:\path\to\tomcat\webapps\WebTest.war
   ```

2. Start Tomcat (if not already running).

3. Tomcat will automatically deploy the application.

4. Access the application at:
   - Home page: `http://localhost:8080/WebTest/`
   - Hello World: `http://localhost:8080/WebTest/hello.action`

### Option 2: Use Tomcat Manager

1. Access Tomcat Manager: `http://localhost:8080/manager/html`

2. Use the "WAR file to deploy" section to upload `target\WebTest-0.0.1-SNAPSHOT.war`

3. Click "Deploy"

## Running the Application

1. Make sure Tomcat 11 is running.

2. Open your web browser and navigate to:
   - `http://localhost:8080/WebTest/` - Home page with link to Hello World
   - `http://localhost:8080/WebTest/hello.action` - Direct Hello World page

## Project Details

- **Framework**: Struts 2.7.1.1
- **Java Version**: 17
- **Servlet API**: Jakarta EE 6.0 (Tomcat 11 compatible)
- **Build Tool**: Maven

## Troubleshooting

- **404 Error**: Make sure the WAR file is deployed correctly and Tomcat is running
- **ClassNotFoundException**: Ensure all dependencies are included in the WAR file (Maven should handle this)
- **JSP Errors**: Verify that Tomcat 11 includes JSP support (it should by default)

## Development

To run in development mode with hot reload, you can use an IDE like IntelliJ IDEA or Eclipse with Tomcat integration, or use Maven plugins like `tomcat7-maven-plugin` (though you may need to configure it for Tomcat 11).



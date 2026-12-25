# First Spring App

Exercise 16, Task 1.

## About the Project

This Spring Boot application demonstrates HTTP request handling and a Thymeleaf greeting page. The home page returns plain text, while the greeting page uses a name supplied in the URL.

## Technologies Used

- Java 17
- Spring Boot 3.0.13 (Spring Web)
- Thymeleaf and HTML
- Maven and Maven Wrapper
- Lombok (optional) and Spring Boot Test

## Features

GreetingController handles GET requests and passes the name query parameter to the model. Thymeleaf renders the greeting page using that value.

## Endpoints

| Request | Result |
| --- | --- |
| GET / | Returns the plain-text welcome message. |
| GET /greeting | Renders the greeting page with the default name, World. |
| GET /greeting?name=Danylo | Renders the greeting page for the supplied name. |

## Project Structure

| Component | Purpose |
| --- | --- |
| FirstSpringAppApplication | Starts the Spring Boot application. |
| GreetingController | Maps the home and greeting requests. |
| templates/greeting.html | Thymeleaf greeting view. |
| static/images/vistula.png | Logo displayed on the greeting page. |
| screenshots/ | Examples of the responses. |

## Running the Application

Requirements: JDK 17. Maven is available through the included Maven Wrapper.

From the project root, start the application on port 8081:

Windows: `.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--server.port=8081"`

macOS/Linux: `./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8081`

Without the port argument, Spring Boot uses its default port 8080. The links below use port 8081.

To run the tests, use `.\mvnw.cmd test` on Windows or `./mvnw test` on macOS/Linux.

## Screenshots

### Home page

**URL:** http://localhost:8081/

The home endpoint returns a plain-text response from the controller.

**Result:** `Hello from my first Spring application!`

![Home](screenshots/hello.png)

### Default greeting

**URL:** http://localhost:8081/greeting

Without a name parameter, the greeting page uses the default name, World.

**Result:** `Hello, World!`; `Welcome to my first Spring Boot application.`; Vistula University logo.

![Greeting](screenshots/greeting-default.png)

### Greeting with a name

**URL:** http://localhost:8081/greeting?name=Danylo

The name parameter customizes the greeting displayed by the Thymeleaf template.

**Result:** `Hello, Danylo!`; `Welcome to my first Spring Boot application.`; Vistula University logo.

![Greeting with name](screenshots/greeting.png)

Logo source: [Vistula University](https://vistula.edu.pl/en/university/for-the-media).


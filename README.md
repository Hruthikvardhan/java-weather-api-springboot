# Java Weather API - Spring Boot

A real-time Weather API project built using Java Spring Boot and OpenWeather API.

## Features

- Fetch real-time weather data using city name
- REST API integration with OpenWeather API
- Dynamic weather response in JSON format
- Simple Spring Boot backend implementation

## Tech Stack

- Java 17
- Spring Boot
- REST API
- Maven
- OpenWeather API

## API Endpoint

Get weather by city:

```text
http://localhost:8080/weather/{city}
```

Example:

```text
http://localhost:8080/weather/hyderabad
```

Home route:

```text
http://localhost:8080/
```

Output:

```text
Please enter city name using /weather/cityname
```

## Project Structure

- HelloController
- WeatherController
- WeatherapiApplication

## Learning Outcome

This project helped me understand:

- API integration
- HTTP requests and responses
- Backend development using Spring Boot
- Real-world API communication

## Author

Hruthik Vardhan

## How to Download this Repository

Clone the repository using:

```bash
git clone https://github.com/Hruthikvardhan/java-weather-api-springboot.git
```

Or click **Code → Download ZIP** on GitHub.

## How to Run Locally

1. Open the project in IntelliJ / Eclipse / VS Code.

2. Run the application using:

```bash
mvn spring-boot:run
```

or directly run:

```text
WeatherapiApplication.java
```

3. Open browser:

```text
http://localhost:8080/
```

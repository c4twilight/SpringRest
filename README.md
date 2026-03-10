# SpringRest

Simple Spring Boot REST API project with sample endpoints for hashing and external API fetch.

## Tech Stack

- Java 17
- Spring Boot 2.7
- Maven

## Run Locally

Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

macOS/Linux:

```bash
./mvnw spring-boot:run
```

Default port is `8081`.

## Build and Test

```bash
mvn test
mvn -DskipTests verify
```

## Main Endpoints

- `GET /talib/home/{vin}`
- `GET /talib/encode/{data}`
- `GET /myapi`
- `GET /yourapi`

## CI Pipeline

GitHub Actions workflow is available at `.github/workflows/ci.yml` and runs:

1. Maven tests
2. Maven verify package

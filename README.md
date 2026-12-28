# REST Assured OAuth 2.0 & POJO Automation Framework

A Java-based API automation project built with **REST Assured**, demonstrating **OAuth 2.0 (Client Credentials)** authentication, **POJO serialization/deserialization** with Jackson Databind, and nested JSON response parsing.

## Tech Stack
- **Language:** Java (JDK 21)
- **API Testing Library:** REST Assured
- **JSON Mapping:** Jackson Databind
- **Build Tool:** Maven
- **IDE:** Eclipse
- **Test Runner:** TestNG

## Key Concepts Covered
- **OAuth 2.0 Client Credentials Flow:** Generating an `access_token` via `POST` form parameters and passing it as a query parameter to access protected endpoints.
- **POJO Deserialization:** Mapping complex nested JSON responses (`GetCourseDetails`, `Courses`, `WebAutomation`, `Api`, `Mobile`) directly to Java objects.
- **Dynamic JSON Parsing:** Iterating through nested course arrays, calculating total course prices, and validating course titles.
- **Reusable Utilities:** Helper methods (`ReusableMethods`) for extracting values from JSON responses.

## Project Structure
```text
RestAssuredApi/
├── src/test/java/
│   ├── org/serialanddeserial/
│   │   ├── GetCourseDetails.java
│   │   ├── Courses.java
│   │   ├── WebAutomation.java
│   │   ├── Api.java
│   │   └── Mobile.java
│   ├── org/utils/
│   │   └── ReusableMethods.java
│   └── placeapi/
│       ├── OauthApi.java
│       ├── ComplexJson.java
│       ├── DynamicJson.java
│       └── MapsApi.java
├── pom.xml
├── .gitignore
└── README.md

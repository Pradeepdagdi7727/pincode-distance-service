# Pincode Distance Service

Spring Boot backend application to calculate distance and duration between two Indian pincodes using Google Distance Matrix API.

## Features
- Calculate distance & duration between pincodes
- Caching using H2 Database
- Stores route history
- REST APIs using Spring Boot

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database
- Google Distance Matrix API

## API Endpoints

### Calculate Distance
POST /api/distance

Request Body:
{
  "fromPincode": "141106",
  "toPincode": "110060"
}

Response:
{
  "distance": "351 km",
  "duration": "5 hours 37 mins"
}

### Get All Routes
GET /api/routes

## How to Run

1. Clone repository
2. Add your Google API key:

export GOOGLE_API_KEY=your_key_here

3. Run:

./mvnw spring-boot:run
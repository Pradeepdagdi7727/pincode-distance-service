# 📍 Pincode Distance Service

A Spring Boot microservice to calculate real-time distance 
and travel duration between any two Indian pincodes using 
Google Distance Matrix API — with intelligent caching.

## ✨ Features

- 🗺️ Calculate distance & duration between any 2 Indian pincodes
- ⚡ Smart caching with H2 Database — avoids redundant API calls
- 📦 Stores complete route history for analytics
- 🔒 Clean REST API design with proper error handling
- 🚀 Lightweight & production-ready Spring Boot app

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot |
| ORM | Spring Data JPA |
| Database | H2 (In-Memory) |
| External API | Google Distance Matrix API |

## 📡 API Endpoints

### Calculate Distance
POST /api/distance

Request:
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

## 🚀 How to Run

### Prerequisites
- Java 17+
- Maven
- Google Distance Matrix API Key

### Steps

# 1. Clone the repository
git clone https://github.com/your-repo/pincode-distance-service

# 2. Add your Google API key
export GOOGLE_API_KEY=your_key_here

# 3. Run the application
./mvnw spring-boot:run

# 4. Access API
http://localhost:8080/api/distance

## 📁 Project Structure
```
src/
├── controller/     # REST API endpoints
├── service/        # Business logic
├── repository/     # Database layer
├── model/          # Entity classes
└── config/         # App configuration
```
## 🔮 Future Improvements

- [ ] Add Redis for distributed caching
- [ ] Support multiple travel modes (driving, transit)
- [ ] Rate limiting for API protection
- [ ] Docker support
- [ ] Swagger UI documentation

## 👨‍💻 Author

Pradeep Dagdi
pradeepdagdi04@gmail.com
github.com/Pradeepdagdi7727

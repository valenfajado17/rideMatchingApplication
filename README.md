# Ride Matching Service

REST API that simulates a ride-matching service for a mobility platform.

---

## Features

- Register a new driver
- Update driver availability and location
- Request a ride
- Automatically assign the nearest available driver
- Complete a ride and make the driver available again
- Retrieve the nearest available drivers
- In-memory data storage (no database)
- Unit tests covering the main business scenarios

---

## Technologies

- Java 17
- Spring Boot 4.1
- Maven 4.0
- JUnit 5

---

---

## Running the Project

### Clone the repository

https://github.com/valenfajado17/rideMatchingApplication.git

### Run the application

Using Maven:

mvn clean
mvn spring-boot:run


The API will start on:

http://localhost:8080

---

## Running the Tests

Run all tests with:

mvn test

---

# API Endpoints

## Register or Update Driver

POST /api/driver

**Request body:**

json
{
"driverId": "D1",
"name": "Luke",
"location": { "x": 2.0, "y": 3.0 }
}

**Response:** '201 Created'
json
{
"driverId": "D1",
"name": "Luke",
"location": { "x": 2.0, "y": 3.0 },
"available": true
}
---

## Update Driver Location

PATCH /api/drivers/{driverId}/location

**Request body:**

json
{
"location": { "x": 5.0, "y": 7.0 }
}


---

## Get Nearest Available Drivers

POST /api/drivers/nearby

**Request body:**

json
{
"location": { "x": 0.0, "y": 0.0 },
"count": 3
}

**Response:** '200 OK'
json
[
{ "driverId": "D1", "name": "Luke",   "location": { "x": 1.0, "y": 0.0 }, "distance": 1.0 },
{ "driverId": "D2", "name": "John", "location": { "x": 2.0, "y": 3.0 }, "distance": 3.61 }
]
---

## Request Ride

POST /api/rides

***Request body:**
json
{
"riderId": "R1",
"pickupLocation": { "x": 0.0, "y": 0.0 }
}


**Response:** '201 Created'

json
{
"rideId": "eee210d3-2f4a-4ecc-9631-1adcd817a99e",
"riderId": "R1",
"driverResponse": {
"driverId": "D2",
"name": "Jonh",
"location": {
"x": 4.2,
"y": 7.1
},
"isAvailable": false
},
"pickuplocation": {
"x": 0.8,
"y": 7.1
},
"status": "ACTIVE",
"createdAt": "2026-06-28T05:48:35.561484Z",
"completedAt": null
}
---

## Complete Ride

POST /api/rides/{rideId}/complete

Marks the ride as completed and makes the assigned driver available again.

---

# Design Decisions

- Data is stored in memory using ConcurrentHashMap.
- Drivers are assigned using the straight-line Euclidean distance.
- Business logic is separated into service classes.
- DTOs are used to separate API contracts from domain models.
- Custom exceptions are used together with a global exception handler to provide meaningful HTTP responses.




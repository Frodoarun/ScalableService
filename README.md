# Seating Service - Event Ticketing System

## 📌 Overview
This is a microservice for managing seat availability, reservation, and release in an Event Ticketing system.

## 🚀 Features
- View seats by event
- Reserve seats (with hold)
- Release seats
- Concurrency handling using optimistic locking
- REST APIs with proper status codes

## 🏗️ Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL / H2
- Docker

## 📡 APIs

### Get Seats
GET /v1/seats?eventId=1

### Reserve Seats
POST /v1/seats/reserve

### Release Seats
POST /v1/seats/release

## 🐳 Run with Docker
```bash
mvn clean package
docker-compose up --build

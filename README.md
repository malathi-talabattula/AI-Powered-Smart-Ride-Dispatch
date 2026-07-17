# 🚖 AI-Powered Smart Ride Dispatch System 
---

## 📖 Overview

AI-Powered Smart Ride Dispatch System is a Full Stack Java application developed using **Spring Boot, MySQL, Thymeleaf, HTML, CSS, Bootstrap, and JavaScript**.

The system provides an intelligent ride booking and dispatch platform where customers can request rides and drivers can manage ride requests efficiently.

The application integrates Artificial Intelligence and Machine Learning concepts such as:

- Demand Forecasting
- Dynamic Pricing
- Fare Prediction
- Intelligent Driver Allocation
- Driver Performance Analysis

The project demonstrates how Java Full Stack Development can be integrated with AI/ML concepts to solve real-world transportation and ride management problems.

---

## 🎯 Problem Statement

Traditional ride-booking systems face several challenges:

- Uneven ride demand
- Inefficient driver allocation
- Static pricing models
- Delayed ride assignment
- Poor ride management

This project proposes an AI-powered solution that predicts ride demand, estimates fares dynamically, assigns drivers intelligently, tracks ride status, and collects customer feedback.

---

## 🤖 AI / Machine Learning Features

### 1. Demand Prediction

The system predicts ride demand levels based on time patterns.

Demand Levels:

- HIGH
- MEDIUM
- LOW

This prediction influences ride pricing and dispatch decisions.

---

### 2. AI Fare Prediction

Ride fare is calculated using:

- Distance
- Traffic Conditions
- Demand Level

Formula:

Fare =
Distance Factor +
Traffic Factor +
Demand Factor

---

### 3. Dynamic Pricing

The system dynamically adjusts fare prices based on:

- Ride Demand
- Peak Hours
- Traffic Conditions

This simulates surge pricing used in real-world ride-sharing platforms.

---

### 4. Intelligent Driver Allocation

The system automatically:

- Finds available drivers
- Distributes ride requests
- Prevents multiple active rides for the same driver
- Assigns rides efficiently

---

### 5. Driver Rating Analysis

Customers can rate drivers after ride completion.

The system:

- Stores ratings
- Calculates average ratings
- Updates driver performance automatically

---

## 🛠️ Technologies Used

### Backend

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Maven

### Database

- MySQL

### Frontend

- HTML5
- CSS3
- Bootstrap 5
- JavaScript
- Thymeleaf

### AI/ML Modules

- Demand Prediction Service
- Fare Prediction Service
- Dynamic Pricing Engine
- Driver Assignment Engine

---

## ✨ Key Features

### Customer Features

- Customer Registration
- Customer Login
- Ride Booking
- Ride Tracking
- Fare Prediction
- Dynamic Pricing
- Driver Rating
- Ride History
- Delete Ride from Dashboard
- Demand Forecast Display

### Driver Features

- Driver Registration
- Driver Login
- Accept Ride
- Reject Ride
- Complete Ride
- Driver Profile
- Ride History
- Earnings Dashboard
- Driver Ratings

### System Features

- Automatic Driver Assignment
- Single Active Ride Restriction
- Demand Forecasting
- Dynamic Pricing
- Fare Prediction
- Ride Status Tracking
- Driver Rating System

---

## 🔄 System Workflow

```text
Customer Request
       ↓
Demand Prediction
       ↓
Fare Prediction
       ↓
Dynamic Pricing
       ↓
Driver Assignment
       ↓
Ride Request Created
       ↓
Driver Accepts Ride
       ↓
Ride Status = ACTIVE
       ↓
Ride Completion
       ↓
Customer Rating
       ↓
Driver Rating Updated
```
---
## Project Structure
```text
SmartRideDispatch-SpringBoot
│
├── src
│
├── main
│ │
│ ├── java
│ │ │
│ │ └── com
│ │ └── smartride
│ │ │
│ │ ├── SmartRideApplication.java
│ │ │
│ │ ├── controller
│ │ ├── AuthController.java
│ │ ├── RideController.java
│ │ ├── DriverController.java
│ │ └── DashboardController.java
│ │ │
│ │ ├── service
│ │ ├── FareService.java
│ │ ├── FarePredictionService.java
│ │ ├── DemandPredictionService.java
│ │ ├── DistanceService.java
│ │ ├── DriverAssignmentService.java
│ │ └── RideService.java
│ │ │
│ │ ├── repository
│ │ ├── CustomerRepository.java
│ │ ├── DriverRepository.java
│ │ └── RideRepository.java
│ │ │
│ │ ├── entity
│ │ ├── Customer.java
│ │ ├── Driver.java
│ │ └── Ride.java
│ │ │
│ │ └── config
│ │ └── SecurityConfig.java
│
└── resources
│
├── static
│ │
├── css
│ ├── dashboard.css
│ ├── auth.css
│ └── telemetry.css
│
├── js
│ ├── dashboard.js
│ ├── map.js
│ └── fare.js
│
└── assets
│
├── templates
│ │
├── index.html
├── login.html
├── register.html
│
├── customer
│ ├── dashboard.html
│ ├── tracking.html
│ └── history.html
│
└── driver
├── dashboard.html
├── active-ride.html
└── earnings.html
│
└── application.properties
│
├── pom.xml
│
└── database
└── smartride.sql

```
---

## Core Features

### Customer Module

- Customer Registration
- Customer Login
- Ride Booking
- Fare Estimation
- Ride Tracking
- Ride History
- Driver Rating
- Demand Forecast Display

### Driver Module

- Driver Registration
- Driver Login
- View Ride Requests
- Accept Ride
- Reject Ride
- Complete Ride
- View Earnings
- View Ratings
- Ride History

---

## Future Enhancements

- Real Machine Learning Model using Python
- Google Maps API Integration
- Live GPS Tracking
- Payment Gateway Integration
- Admin Dashboard
- Analytics Dashboard
- Mobile Application
- Traffic Prediction Model
- Ride Recommendation Engine

---
## Installation

### Configure Database

Update application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/smartride
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Run Application

```bash
mvn spring-boot:run
```

### Open Browser

```text
http://localhost:8080
```

---

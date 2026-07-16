🏐SmartRide Dispatch – Dynamic Pricing & Driver Allocation Platform

    SmartRide Dispatch is a full-stack ride booking and management application developed using Java, Spring Boot, MySQL, Thymeleaf, HTML, CSS, and Bootstrap.

    The main objective of this project is to provide a platform where customers can book rides and drivers can manage ride requests efficiently. The system automates driver assignment, fare calculation, ride tracking, ride completion, and driver rating.

    In this application, customers can register, log in, book rides, view ride details, track ride status, and rate drivers after ride completion. Drivers can register, log in, view ride requests, accept or reject rides, complete rides, monitor earnings, and view their ratings.

    The backend of the application is developed using Spring Boot and follows the MVC (Model-View-Controller) architecture. Spring Data JPA and Hibernate are used for database operations and object-relational mapping. MySQL is used as the database to store customer, driver, and ride information.

    The frontend is developed using HTML, CSS, Bootstrap, and Thymeleaf. Thymeleaf is used to dynamically display data from the backend on web pages.

🏐Technologies Used
    Java 17
    Spring Boot
    Spring MVC
    Spring Data JPA
    Hibernate
    MySQL
    Thymeleaf
    HTML5
    CSS3
    Bootstrap 5
    Maven
    Apache Tomcat
🏐Main Features
    Customer Registration and Login
    Driver Registration and Login
    Ride Booking System
    Driver Assignment
    Dynamic Fare Calculation
    Ride Status Tracking
    Ride Completion
    Driver Earnings Management
    Driver Rating System
    Ride History
🏐Project Workflow
    Customer logs into the system.
    Customer enters pickup and destination locations.
    The system calculates fare and creates a ride request.
    An available driver receives the ride request.
    The driver accepts the ride.
    Ride status changes to Active.
    After reaching the destination, the driver completes the ride.
    The customer rates the driver.
    Driver rating and ride history are updated in the database.
🏐Future Enhancements
    Google Maps Integration
    Live GPS Tracking
    Online Payment Gateway
    Admin Dashboard
    Mobile Application
    AI-Based Demand Prediction
    Analytics and Reports
🏐Project Structure
    SmartRideDispatch-SpringBoot
    │
    ├── src
    │   └── main
    │
    │       ├── java
    │       │   └── com
    │       │       └── smartride
    │       │
    │       │           ├── SmartRideApplication.java
    │       │
    │       │           ├── controller
    │       │           │   ├── AuthController.java
    │       │           │   ├── RideController.java
    │       │           │   ├── DriverController.java
    │       │           │   └── DashboardController.java
    │       │
    │       │           ├── service
    │       │           │   ├── FareService.java
    │       │           │   ├── DistanceService.java
    │       │           │   ├── DriverAssignmentService.java
    │       │           │   └── RideService.java
    │       │
    │       │           ├── repository
    │       │           │   ├── CustomerRepository.java
    │       │           │   ├── DriverRepository.java
    │       │           │   └── RideRepository.java
    │       │
    │       │           ├── entity
    │       │           │   ├── Customer.java
    │       │           │   ├── Driver.java
    │       │           │   └── Ride.java
    │       │
    │       │           └── config
    │       │               └── SecurityConfig.java
    │
    │       └── resources
    │
    │           ├── static
    │           │
    │           │   ├── css
    │           │   │   ├── dashboard.css
    │           │   │   ├── auth.css
    │           │   │   └── telemetry.css
    │           │
    │           │   ├── js
    │           │   │   ├── dashboard.js
    │           │   │   ├── map.js
    │           │   │   └── fare.js
    │           │
    │           │   └── assets
    │           │
    │           ├── templates
    │           │
    │           │   ├── index.html
    │           │   ├── login.html
    │           │   ├── register.html
    │           │
    │           │   ├── customer
    │           │   │   ├── dashboard.html
    │           │   │   ├── tracking.html
    │           │   │   └── history.html
    │           │
    │           │   └── driver
    │           │       ├── dashboard.html
    │           │       ├── active-ride.html
    │           │       └── earnings.html
    │           │
    │           └── application.properties
    │
    ├── pom.xml
    │
    └── database
        └── smartride.sql
🏐Screenshorts
    ![alt text](image-7.png)
    ![alt text](image-8.png)
    ![alt text](image-9.png)
    ![alt text](image.png)
    ![alt text](image-1.png)
    ![alt text](image-2.png)
    ![alt text](image-3.png)
    ![alt text](image-4.png)
    ![alt text](image-5.png)
    ![alt text](image-6.png)
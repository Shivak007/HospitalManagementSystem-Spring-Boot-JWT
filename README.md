# Hospital Management System (Spring Boot + JWT)

## Overview
A simple backend project using Spring Boot with JWT authentication and secured CRUD APIs for patient management.

---

## Features
- User Registration & Login  
- JWT Token Generation & Validation  
- Secure APIs using Spring Security  
- Patient CRUD Operations  

---

## Technologies
- Java  
- Spring Boot  
- Spring Security  
- JWT  
- Spring Data JPA  
- MySQL  
- Lombok  

---

## Setup
---
### Database
CREATE DATABASE hospital_db;

---

### application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db  
spring.datasource.username=root  
spring.datasource.password=yourpassword  

spring.jpa.hibernate.ddl-auto=update  
spring.jpa.show-sql=true  

jwt.secret=your_secret_key  
jwt.expiration=86400000  

---

## Run
Run HospitalManagementApplication.java

---

## APIs
---
### Auth
POST /api/auth/register  
POST /api/auth/login  

---

### Patient (Secured)
POST /api/patients  
GET /api/patients  
GET /api/patients/{id}  
PUT /api/patients/{id}  
DELETE /api/patients/{id}  

---

## Summary
Spring Boot backend with JWT authentication and secured patient CRUD APIs.

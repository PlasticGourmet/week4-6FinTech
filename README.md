# Customer Management REST API
## 📌 Project Overview

This project is a RESTful API developed using Spring Boot to manage customer-related data in a structured and scalable manner.

The system follows REST architectural principles and supports full CRUD (Create, Read, Update, Delete) operations using standard HTTP methods.

The application simulates a real-world customer management system where different aspects of customer information are handled through separate API endpoints.

## 🎯 Project Objectives

To understand and implement REST architecture

To design resource-based APIs

To perform CRUD operations using HTTP methods

To implement layered backend architecture

To validate and process JSON requests

To test APIs using Postman

## 🏗️ Architecture Used

The project follows a layered architecture:

Controller Layer – Handles HTTP requests and responses

Service Layer – Contains business logic

Repository Layer – Manages database interaction

DTO Layer – Transfers data between client and server

Entity Layer – Represents database tables

This structure ensures separation of concerns and clean code organization.

## 🌐 REST Principles Followed

The API implementation follows key REST principles:

Stateless Communication – Each request is independent

Resource-Based URLs – Each endpoint represents a resource

Use of Standard HTTP Methods

JSON Data Format for communication

Appropriate HTTP Status Codes

## 🔁 HTTP Methods Implemented

POST – Create new records

GET – Retrieve existing records

PUT – Update existing records

DELETE – Remove records

Each method follows REST conventions and returns appropriate HTTP status responses.

## 🧪 API Testing

All APIs were tested using Postman.

Postman was used to:

Send HTTP requests

Provide JSON request bodies

Validate responses

Debug errors such as 400, 404, and 500

Verify database persistence

## ✅ Key Learning Outcomes

Practical implementation of REST APIs

Understanding of layered backend development

Handling JSON request/response mapping

Implementing validation using annotations

Debugging API errors using logs and Postman

Managing relationships between resources

## 📌 Conclusion

This project successfully demonstrates the implementation of a RESTful API using Spring Boot.

It highlights proper API design, structured backend development, validation handling, and real-time testing using Postman.

The system is scalable, modular, and follows industry-standard REST conventions.

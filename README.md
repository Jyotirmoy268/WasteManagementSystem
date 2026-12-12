# Waste Management System

A Java-based web application designed to manage recyclable waste materials and facilitate waste product purchases through an online platform.

## Project Overview

The Waste Management System allows administrators to manage waste products and registered users to browse and purchase recyclable materials. The system automatically updates available stock and maintains purchase records.

## Technologies Used

- Java
- JSP (JavaServer Pages)
- Java Servlet
- JDBC
- MySQL
- HTML
- CSS
- JavaScript
- Apache Tomcat 9
- Eclipse IDE
- Git and GitHub

## Admin Module

- Admin login and logout
- Add waste products
- Upload product images
- View available products
- Update product information
- Delete products
- View customer purchase records

## User Module

- User registration
- User login and logout
- Browse waste products
- View product images
- Purchase waste materials
- Automatic price calculation
- View personal purchase history

## Key Features

- Session-based authentication
- Role-based access checks
- CRUD operations
- Product image upload and retrieval
- Automatic stock management
- JDBC transaction management
- PreparedStatement-based database operations
- MVC architecture with DAO pattern

## Project Architecture

JSP → Servlet → DAO → JDBC → MySQL

## Database Tables

- users
- admins
- waste
- purchases

## Installation and Setup

1. Clone or download the repository.
2. Import the project into Eclipse as an existing project.
3. Configure Apache Tomcat 9.
4. Configure Dynamic Web Module 4.0.
5. Install MySQL Server.
6. Execute database.sql on a fresh database.
7. Configure database credentials in DBConnection.java or through environment variables, depending on the configuration used.
8. Add MySQL Connector/J to WEB-INF/lib if it is missing.
9. Run the project on Tomcat.

## Application URL

http://localhost:8080/WasteManagementSystem/

## Demo Admin Credentials

Username: admin

Password: root

These credentials are intended for local demonstration only.

## Image Storage

Uploaded product images are stored in the wastmag-uploads directory inside the operating system user's home directory. Image filenames are stored in MySQL.

## Future Enhancements

- Password hashing and stronger security
- Online payment integration
- Shopping cart
- Product search and filtering
- Product image replacement
- Cloud-based image storage

## Disclaimer

This project is developed for academic and educational purposes. It is not intended for production deployment without additional security improvements.

## Developer

Jyotirmoy Chatterjee
# Java_Project
EcoBites Restaurant Management System - A comprehensive JavaFX application for managing restaurant operations, including customer orders, beneficiary services, and administrative functions. Developed as a first-year university assignment scoring 72%.

**EcoBites Restaurant Management System**

A complete restaurant management system built with JavaFX and MySQL, designed to handle customer orders, beneficiary services, and administrative functions for the EcoBites restaurant.

**📊 Project Overview**
Grade Achieved: 72%
Academic Level: First Year University

This project demonstrates fundamental programming concepts including object-oriented design, database integration, and GUI development using JavaFX.

**🏗️ System Architecture**
The application follows a multi-tier architecture with three main user roles:

**👥 User Roles**
# Customer
Place food orders
View order history
Modify/cancel orders
Mark orders as collected

# Beneficiary
Specialized ordering system
Order management
Similar to customer with tailored services

# Admin
Manage product inventory
View all orders
Generate sales reports
Track food waste
Stock management

**🍽️ Features**
# Core Functionality
Multi-user authentication system
Real-time inventory management
Order processing and tracking
Sales reporting and analytics
Waste management logging
Stock level monitoring

**Menu Items**
Croissant, Pancake, Meatpie, Fishroll, Samosa
Coke, Pepsi, Coffee, Tea

**🛠️ Technical Stack**
Frontend: JavaFX
Backend: Java
Database: MySQL
Architecture: MVC Pattern
Build Tool: Standard Java Project

**📁 Project Structure**
src/
├── Assignment/
│   ├── Admin.java                 # Admin authentication
│   ├── adminRegLogin.java         # Admin registration/login UI
│   ├── AdminScreen.java           # Admin dashboard
│   ├── Beneficiary.java           # Beneficiary authentication  
│   ├── beneficiaryRegLogin.java   # Beneficiary registration/login
│   ├── BeneficiaryScreen.java     # Beneficiary dashboard
│   ├── Customer.java              # Customer authentication
│   ├── CustomerRegLogin.java      # Customer registration/login
│   ├── CustomerScreen.java        # Customer dashboard
│   ├── Dashboard.java             # Main application entry point
│   ├── DatabaseConnection.java    # Database configuration
│   ├── EcoBites.java              # Application main class
│   ├── Helper.java                # UI utility functions
│   └── StyleConstants.java        # CSS styling constants

**🚀 Installation & Setup**
# Prerequisites
Java 17 or higher
JavaFX SDK
MySQL Database

**Database Configuration**
# Create a MySQL database
Set environment variables:

```bash
DB_URL=jdbc:mysql://localhost:3306/ecobites
DB_USER=your_username           # your sql database username
DB_PASSWORD=your_password       # your sql database password


**🗃️ Database Schema**
Key Tables:
customer - Customer information and authentication
beneficiary - Beneficiary user data
admin - Administrator accounts
product - Menu items and stock levels
orders - Order records and status
waste - Food waste tracking



**Running the Application**
```bash
java Assignment.EcoBites



📊 Academic Context
This project was developed as part of a first-year programming curriculum, demonstrating:

Object-Oriented Programming principles
Database integration with JDBC
GUI development with JavaFX
Software architecture and design patterns
Exception handling and error management



🎯 Learning Outcomes
72% Grade reflecting solid understanding of core concepts
Practical implementation of multi-tier architecture
Database design and CRUD operations
User interface design and event handling
Code organization and maintainability



**🔧 Future Enhancements**
Potential improvements for academic growth:
Payment integration system
Advanced reporting features
Email notifications
Mobile companion application
Enhanced security features



👨‍💻 Development Notes
This project represents my early journey in software development during my first year of university. The 72% grade reflects a strong foundation in Java programming with room for growth in advanced software engineering concepts.
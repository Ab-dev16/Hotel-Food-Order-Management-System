
# Hotel Food Order Management System

A Java OOP console-based application for managing food items and customer orders in a hotel.

## Project Overview

The Hotel Food Order Management System is developed using Java Object-Oriented Programming concepts. It provides a menu-driven interface for managing food items and orders.

## Features

### Food Management
- Add food items
- View available food items
- Update food information
- Delete food items
- Search for food items

### Order Management
- Place customer orders
- View orders
- Update orders
- Delete orders
- Search for orders

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- NetBeans IDE
- Git and GitHub

## Main OOP Concepts

- Classes and Objects
- Inheritance
- Encapsulation
- Methods
- ArrayList

## Project Structure

```text
HOTELORDERSYSTEMS/
├── nbproject/
├── src/
│   └── CS/
│       └── COM/
│           ├── Customer.java
│           ├── FoodItem.java
│           ├── HotelSystem.java
│           ├── MenuService.java
│           ├── Order.java
│           ├── OrderItem.java
│           ├── OrderService.java
│           └── Person.java
├── .gitignore
├── build.xml
├── manifest.mf
└── README.md
```

## How to Run

### Requirements
- Java JDK 23 or compatible JDK
- Terminal or command prompt

### Compile the Project

Open the project root directory in the terminal and run:

```powershell
New-Item -ItemType Directory -Force -Path out
javac -d out (Get-ChildItem .\src -Recurse -Filter *.java).FullName
```

### Run the Application

```powershell
java -cp out CS.COM.HotelSystem
```

## Author

**Ab-dev16**

GitHub: https://github.com/Ab-dev16

## Project Type

Java OOP Academic Project

# Airline Management & Booking System

A complete Java console-based Airline Management and Booking System built using Object-Oriented Programming principles with JSON file storage.

## Features

### 🛫 Passenger Features

- **Select Airline Type** (Domestic/International)
- **View Available Flights**
- **Search Flights** by source, destination, and date
- **Book Tickets** with seat selection
- **Cancel Bookings**
- **View Personal Bookings**
- **User Registration & Login**

### 👨‍💼 Admin Features

- **Add New Flights**
- **Update Flight Details**
- **Delete Flights**
- **View All Bookings**
- **Manage System Data**
- **Save/Load Data from JSON**

### 💾 Data Management

- **JSON File Storage** (no database required)
- **Automatic Data Persistence**
- **Data Backup & Restoration**

## Technology Stack

- **Java** (Core OOP concepts)
- **Gson Library** (JSON serialization/deserialization)
- **File I/O Operations**
- **Console-based UI**

## Prerequisites

- Java JDK 8 or higher
- Gson library (included in setup)

## Quick Setup Guide

### Step 1: Download and Extract

```bash
# Create project directory
mkdir AirlineSystem
cd AirlineSystem

AirlineSystem/
├── src/
│   ├── AirlineType.java
│   ├── BookingStatus.java
│   ├── User.java
│   ├── Admin.java
│   ├── Passenger.java
│   ├── Airline.java
│   ├── Flight.java
│   ├── Booking.java
│   ├── UserService.java
│   ├── UserServiceImpl.java
│   ├── FlightService.java
│   ├── FlightServiceImpl.java
│   ├── BookingService.java
│   ├── BookingServiceImpl.java
│   ├── JsonStorageUtil.java
│   └── Main.java
├── lib/
│   └── gson-2.8.9.jar
└── bin/

```

### Step 2 : Download Gson Library \*\*\*

```bash

# Using PowerShell (Windows)
Invoke-WebRequest -Uri "https://repo1.maven.org/maven2/com/google/code/gson/gson/2.8.9/gson-2.8.9.jar" -OutFile "lib/gson-2.8.9.jar"

# Or manually download from:
# https://mvnrepository.com/artifact/com.google.code.gson/gson/2.8.9
# Place the JAR file in lib/gson-2.8.9.jar



```

### Create bin directory

```bash
mkdir -Force bin

```

# Compile all Java files

```bash
javac -cp "lib/gson-2.8.9.jar" -d bin src/*.java

```

# If you get compilation errors, try compiling individually:

```bash

javac -cp "lib/gson-2.8.9.jar" -d bin src/AirlineType.java src/BookingStatus.java
javac -cp "bin;lib/gson-2.8.9.jar" -d bin src/User.java src/Admin.java src/Passenger.java
javac -cp "bin;lib/gson-2.8.9.jar" -d bin src/Airline.java src/Flight.java src/Booking.java
javac -cp "bin;lib/gson-2.8.9.jar" -d bin src/JsonStorageUtil.java
javac -cp "bin;lib/gson-2.8.9.jar" -d bin src/*Service*.java
javac -cp "bin;lib/gson-2.8.9.jar" -d bin src/Main.java

```

# Run

```bash


java -cp "bin;lib/gson-2.8.9.jar" Main

```

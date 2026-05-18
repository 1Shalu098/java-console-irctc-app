# IRCTC Railway Reservation System

A simple console-based Railway Reservation System developed in Java using Object-Oriented Programming concepts.

This project allows users to:

- Register and Login
- Search Trains
- Book Tickets
- View Booked Tickets
- Cancel Tickets
- View All Available Trains

---

# Features

## User Management
- User Registration
- User Login & Logout
- Session Handling

## Train Management
- Search trains by source and destination
- View all available trains
- Check seat availability

## Ticket Booking
- Book train tickets
- Auto-generated Ticket IDs
- Seat availability management
- Ticket cancellation

---

# Technologies Used

- Java
- OOP Concepts
- Collections Framework
- ArrayList
- HashMap
- Iterator
- Scanner Class

---

# Project Structure

```bash
├── IRCTCAPP.java
├── User.java
├── UserService.java
├── Train.java
├── Ticket.java
├── BookingService.java
```

---

# Classes Description

## User.java
Stores user information:
- Username
- Password
- Full Name
- Contact

## Train.java
Handles train details:
- Train ID
- Train Name
- Source
- Destination
- Total Seats
- Available Seats

## Ticket.java
Represents booked ticket:
- Ticket ID
- User Details
- Train Details
- Number of Seats

## UserService.java
Manages:
- Registration
- Login
- Logout
- Current User Session

## BookingService.java
Handles:
- Train Searching
- Ticket Booking
- Ticket Cancellation
- Train Listing

## IRCTCAPP.java
Main application class containing:
- Menu System
- User Interaction
- Application Flow

---

# How to Run

## Step 1: Compile the Project

```bash
javac *.java
```

## Step 2: Run the Application

```bash
java IRCTCAPP
```

---

# Sample Menu

```text
------Welcome to IRCTC APP------

1. Register
2. Login
3. Exit
```

After Login:

```text
-----User Menu-----

1. Search Trains
2. Book Tickets
3. View My Tickets
4. Cancel Tickets
5. View All Trains
6. Logout
```

---

# Example Workflow

1. Register a new user
2. Login using username/password
3. Search trains
4. Select Train ID
5. Book seats
6. View booked tickets
7. Cancel tickets if needed

---

# Important Fixes Implemented

## Seat Availability Bug Fixed
Available seats are now initialized correctly.

### Before
```java
this.AvailableSeats = 0;
```

### After
```java
this.AvailableSeats = totalSeats;
```

## Ticket ID Generation Fixed
Removed incorrect reassignment of ticket ID.

---

# Future Improvements

- Database Integration (MySQL)
- Admin Panel
- Password Encryption
- PNR Status
- Waiting List
- GUI using Java Swing/JavaFX
- Online Payment Integration

---

# Concepts Used

- Encapsulation
- Constructor
- Method Overriding
- Collections
- Iterators
- Object-Oriented Design

---

# Author

Developed by [Your Name]

---

# License

This project is for learning and educational purposes.
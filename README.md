# Bus Booking System

A console-based Bus Booking System developed in Java. This project simulates real-world bus reservation functionality including ticket booking, payment processing, cancellation, and administrative controls.

## Version
v1.0 - Stable Release

## Features

### User Features
- View available buses
- Search buses by route
- Book tickets with seat selection
- Multiple passenger support
- Fare calculation based on distance and bus type
- Make payments using:
  - Credit/Debit Card
  - UPI
  - Net Banking
- Cancel tickets
- View booking history

### Admin Features
- Secure admin login
- Add new buses
- Update bus details
- Delete buses
- View all bookings

## System Highlights
- Object-Oriented Design (OOP)
- Modular architecture (19 Java classes)
- Custom exception handling
- Real-time system clock display
- Input validation for robust user interaction

## Project Structure

```
Bus Booking System/
│
├── Main.java
├── BookingSystem.java
├── Admin.java
├── Bus.java
├── ACBus.java
├── ExpressBus.java
├── EVBus.java
├── SleeperACBus.java
├── Route.java
├── Seat.java
├── Passenger.java
├── Ticket.java
├── Cancellation.java
├── FareCalculator.java
├── Payment.java
├── CardPayment.java
├── UPIPayment.java
├── NetBankingPayment.java
├── UchitException.java
```

## Technologies Used
- Java (Core Java, OOP Concepts)
- Java Time API (LocalDate, LocalDateTime)
- Collections Framework

## How to Run

1. Compile all Java files:
   ```bash
   javac *.java
   ```

2. Run the application:
   ```bash
   java Main
   ```

## Admin Credentials
- Username: admin
- Password: Admin@123

## Future Improvements
- Database integration (MySQL)
- GUI (JavaFX or Swing)
- Online payment gateway integration
- User authentication system
- Real-time seat locking

## Author
Uchit Kamdar

## License
This project is for educational purposes.

---

Generated on 01-05-2026

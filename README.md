# 🏨 Simple CRUD Hotel Reservation System  

A simple Java-based hotel reservation management system demonstrating clean OOP design, repository-service architecture, and fully tested service layers using JUnit 5.

This project is perfect for learning:
- Java OOP  
- CRUD operations  
- Repository pattern  
- Service layer business logic  
- In-memory data management  
- Unit testing with JUnit  
- Git best practices  

---

## Features

### **Room Management**
- Add new rooms  
- Find room by ID  
- Find room by type (STANDARD, DELUXE, SUITE, etc.)  
- Check room availability  
- Get available/unavailable rooms  
- Delete rooms  

### **Customer Management**
- Add customer  
- Find customer by ID  
- Update customer details  
- Delete customer  
- List all customers  

### **Booking Management**
- Create a booking  
- Find booking by ID  
- Find bookings by room  
- Find bookings by customer  
- Check if a room is already booked  
- List all bookings  

### **Service Layer**
Each module has a dedicated service implementing business logic:
- `RoomService`  
- `CustomerService`  
- `BookingService`  

---

## 🧪 Unit Testing (JUnit 5)

The project includes test coverage for:
- RoomServiceTest  
- CustomerServiceTest  
- BookingServiceTest  

Testing ensures correctness of:
- Data retrieval  
- Filtering  
- CRUD operations  
- Business rules  

---

## 📂 Project Structure

```

src/
├── Data/
│   ├── Model/
│   │   ├── Room.java
│   │   ├── RoomType.java
│   │   ├── Customer.java
│   │   └── Booking.java
│   └── Repository/
│       ├── RoomRepository.java
│       ├── CustomerRepository.java
│       └── BookingRepository.java
│
├── Service/
│   ├── RoomService.java
│   ├── CustomerService.java
│   ├── BookingService.java
│   └── (Tests)
│       ├── RoomServiceTest.java
│       ├── CustomerServiceTest.java
│       └── BookingServiceTest.java
│
├── Main.java



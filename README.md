# EntertainmentShows_OOPS_java
Deep dived into Java OOPS- A mini project for Entertainment Shows Booking System, Comprises of Abstraction, Polymorphism, with RTTI and Downcasting for specialized methods implementing dynamic binding , Contract oriented Interface based system for Booking, structured into Customer, Entertainment, and Booking services,  Java  8 features for Sorting.


The project is built on three independent Service APIs (Admin/User level) that handle specific business domains:

1. **Customer Service**: Manages user lifecycles, including registration, authentication, and validation.
2. **Entertainment Service**: Handles the CRUD operations for show listings (Movies, Dramas, Concerts).
3. **Booking Service**: Orchestrates the interaction between Customers and Shows to process transactions and generate vouchers.

## 🛠️ Technical Decisions & Methodology

### 🔹 Why OOPS & Polymorphism?
We used **Dynamic Binding** through a unified `accept()` method. This allows the system to remain generic; the "Admin API" calls one method, and Java determines which specific show data to capture at runtime.

### 🔹 Interface Contracts (`Show_Ticket`)
By using an interface-driven approach for bookings, the system follows the **Open-Closed Principle**. New show types can be added without modifying the core `BookingService` logic.

### 🔹 Data Structures & Efficiency
- **ArrayList**: Chosen for high-speed retrieval of show data.
- **Iterators**: Used for "Delete" functionality to avoid `ConcurrentModificationException`, ensuring safe data removal during traversal.
- **Java 8 Lambdas**: Implemented for the sorting engine to provide multiple administrative views (Price, Date, Title) with minimal code overhead.

### 🔹 Custom Exception Framework
Instead of generic errors, the system uses a custom hierarchy (`DuplicateCustomerException`, `ConcertPassException`) to map business logic failures directly to the service layer.

## 📂 Important Hirarchy of Project Structure
- `com.customers`: Customer models and `CustomerService` logic.
- `com.shows`: Domain hierarchy for Movies, Dramas, and Concerts.
- `com.interface_ticket`:  The Booking Contract.
- `com.entertainment_service`: Show management and search APIs.
- `com.validations`: Centralized business rule validation.
- `com.tester`: Menu-driven tester classes for each service layer.

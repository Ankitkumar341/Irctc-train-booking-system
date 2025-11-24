# 🚂 IRCTC Train Booking System

A comprehensive Java-based railway reservation system that simulates the Indian Railway Catering and Tourism Corporation (IRCTC) booking platform. This console application provides a complete ticket booking experience with user authentication, seat selection, and booking management.

## ✨ Features

### 🔐 User Management
- **Secure Registration**: Create new accounts with username and password
- **Authentication**: Login with encrypted password verification using BCrypt
- **Session Management**: Maintain user sessions throughout the booking process

### 🚆 Train Operations
- **Train Search**: Find trains by source and destination stations
- **Route Display**: View complete train routes and station stops
- **Real-time Availability**: Check seat availability across different coaches

### 🎫 Booking System
- **Interactive Seat Selection**: Choose specific row and seat numbers
- **Multiple Booking Support**: Book multiple tickets for different journeys
- **Booking History**: View all your past and current bookings
- **Cancellation**: Cancel existing bookings using ticket ID

### 💾 Data Persistence
- **JSON Storage**: All data stored in easy-to-read JSON format
- **Automatic Backup**: System maintains data integrity across sessions
- **File Management**: Robust file handling with automatic directory creation

## 🛠️ Technology Stack

- **Language**: Java 21
- **Build Tool**: Gradle 8.x
- **Security**: BCrypt for password hashing
- **Data Format**: JSON for data storage
- **Libraries**: 
  - Jackson for JSON processing
  - JBCrypt for password encryption

## 🚀 Getting Started

### Prerequisites
- Java 21 or higher
- Gradle (included via wrapper)

### Installation & Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/irctc-booking-system.git
   cd irctc-booking-system
   ```

2. **Build the project**
   ```bash
   ./gradlew build
   ```

3. **Run the demo** (Quick showcase of features)
   ```bash
   ./gradlew demo
   ```

4. **Start the interactive application**
   ```bash
   ./gradlew run
   ```

## 🎮 Usage Guide

### Demo Mode
Experience all features with pre-configured data:
```bash
./gradlew demo
```
- **Demo User**: `demo_user` / `demo123`
- **Sample Route**: Bangalore → Jaipur → Delhi

### Interactive Mode
```bash
./gradlew run
```

#### Main Menu Options:
1. **Sign Up** - Create a new user account
2. **Login** - Access your account
3. **Fetch Booking** - View your booking history
4. **Search Train** - Find trains by route
5. **Book Seat** - Reserve seats on available trains
6. **Cancel Booking** - Cancel existing reservations
7. **Exit** - Close the application

### Sample Workflow
1. **Register**: Create account with username/password
2. **Login**: Authenticate with your credentials
3. **Search**: Enter source and destination stations
4. **Select**: Choose from available trains
5. **Book**: Pick your preferred seat
6. **Confirm**: Receive booking confirmation with ticket ID

## 📁 Project Structure

```
irctc-booking-system/
├── app/
│   ├── src/main/java/ticket/booking/
│   │   ├── App.java                 # Main application entry point
│   │   ├── Demo.java                # Demo showcase functionality
│   │   ├── entities/
│   │   │   ├── User.java            # User data model
│   │   │   ├── Train.java           # Train data model
│   │   │   └── Ticket.java          # Ticket data model
│   │   ├── services/
│   │   │   ├── UserBookingServices.java  # Core business logic
│   │   │   └── TrainService.java    # Train operations
│   │   ├── util/
│   │   │   └── UserServicesUtil.java # Utility functions
│   │   └── localDb/
│   │       ├── users.json           # User data storage
│   │       └── trains.json          # Train data storage
│   └── build.gradle                 # App dependencies
├── gradle/                          # Gradle wrapper files
├── gradlew & gradlew.bat           # Gradle wrapper scripts
└── README.md                       # Project documentation
```

## 🗂️ Data Models

### User
```json
{
  "userId": "unique-uuid",
  "name": "username",
  "hashedPassword": "bcrypt-hash",
  "ticketBooked": [/* array of tickets */]
}
```

### Train
```json
{
  "trainId": "train-001",
  "trainNo": "12345",
  "stations": ["source", "intermediate", "destination"],
  "seats": [[/* 2D seat matrix */]]
}
```

### Ticket
```json
{
  "ticketId": "unique-uuid",
  "userId": "user-uuid",
  "source": "station",
  "destination": "station",
  "dateOfBooking": "timestamp",
  "train": {/* train object */}
}
```

## 🔒 Security Features

- **Password Encryption**: All passwords hashed using BCrypt
- **Input Validation**: Comprehensive input sanitization
- **Session Security**: Secure session management
- **Data Integrity**: Protected file operations

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request



## 🆘 Support

For support and questions:
- Create an issue in this repository
- Contact the development team



**Made with ❤️ for Indian Railway Passengers**

*This is an educational project demonstrating Java programming concepts and is not affiliated with the official IRCTC.*

- **Password Hashing**: Uses BCrypt for secure password storage
- **Session Management**: User authentication required for booking operations
- **Data Validation**: Input validation for all user operations

## Sample Data

The application comes with pre-configured sample data:

### Trains
- **Train 12354**: bangalore → jaipur → delhi
- **Train 12635**: mumbai → pune → bangalore  
- **Train 12951**: delhi → agra → jhansi → mumbai

### Users
- Sample user "Ankit Kumar" with existing bookings

## Error Handling

The application handles various error scenarios:
- Invalid login credentials
- Train not found for route
- Seat already booked
- Invalid ticket ID for cancellation
- File I/O errors for data persistence


## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add/update tests
5. Submit a pull request

## License

This project is for educational purposes and demonstrates object-oriented programming concepts in Java.
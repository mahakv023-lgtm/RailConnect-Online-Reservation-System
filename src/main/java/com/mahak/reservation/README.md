# 🚆 RailConnect – Online Reservation System

A desktop-based railway reservation application developed using **Java, Java Swing, JDBC, and SQLite**. RailConnect allows users to register, log in, search for trains, book tickets, view reservations, and cancel bookings through a simple graphical interface.

## ✨ Features

- **User Registration & Login** – Secure user authentication.
- **Password Security** – Passwords are protected using PBKDF2WithHmacSHA256 hashing.
- **Train Search** – Search for available trains using train details.
- **Ticket Booking** – Book railway tickets and generate a unique PNR.
- **Reservation Management** – View existing reservation details.
- **Ticket Cancellation** – Cancel previously booked tickets.
- **SQLite Database** – Store user, train, and reservation information.
- **Graphical User Interface** – Interactive interface built using Java Swing.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Core programming language |
| Java Swing | Desktop user interface |
| JDBC | Database connectivity |
| SQLite | Database management |
| Maven | Dependency and project management |
| Git & GitHub | Version control |

## 🎨 UI Design

RailConnect features a warm, Japanese travel-inspired visual theme with earthy brown, terracotta, sand, and ivory tones.

## 📂 Project Structure

```text
OnlineReservationSystem/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/mahak/reservation/
│       │       ├── Main.java
│       │       ├── DBConnection.java
│       │       ├── DatabaseSetup.java
│       │       ├── TrainData.java
│       │       ├── TrainSearch.java
│       │       ├── PasswordUtil.java
│       │       ├── UserService.java
│       │       ├── LoginFrame.java
│       │       ├── DashboardFrame.java
│       │       ├── TrainSearchFrame.java
│       │       ├── ReservationService.java
│       │       ├── BookingFrame.java
│       │       ├── CancellationFrame.java
│       │       ├── ReservationViewFrame.java
│       │       └── Theme.java
│       │
│       └── resources/
│           └── images/
│               └── railconnect-login.png
│
├── pom.xml
└── README.md
```

## ⚙️ Requirements

Make sure you have installed:

- Java JDK 21 or later
- Apache Maven
- Visual Studio Code or another Java IDE

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/YOUR-USERNAME/OnlineReservationSystem.git
```

### 2. Open the project

Open the project folder containing `pom.xml` in Visual Studio Code.

### 3. Build the project

Open the terminal in the project root and execute:

```bash
mvn clean package
```

### 4. Run the application

Open `Main.java` and run it using the Java extension in VS Code.

## 🚉 Sample Train Data

The application includes sample train records such as:

| Train Number | Train Name | Source | Destination |
|---|---|---|---|
| 12001 | Shatabdi Express | Bhopal | New Delhi |
| 12155 | Habibganj Express | Bhopal | Mumbai |
| 12615 | Grand Trunk Express | Chennai | New Delhi |
| 11057 | Amritsar Express | Mumbai | Amritsar |

*These are sample records for demonstrating the application.*

## 🔐 Security

- Password hashing using PBKDF2WithHmacSHA256.
- Database operations handled through JDBC.
- SQLite used for local data persistence.

## 🔮 Future Improvements

- Admin dashboard for train management.
- Online payment integration.
- Real-time train availability.
- PDF ticket generation.
- Improved booking history and reporting.

## 👩‍💻 Developer

**Mahak Vishwakarma**

Computer Science Engineering Student

Developed as a Java desktop application project to demonstrate object-oriented programming, database connectivity, and GUI development.

---

⭐ If you find this project interesting, feel free to explore the repository!
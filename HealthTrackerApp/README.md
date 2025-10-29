# Health Tracker Application

A comprehensive Spring Boot web application for tracking periodic health checkups, test results, and generating health reports.

## 🎯 Features

- **User Management**: Add, view, update, and delete users
- **Health Checkups**: Record and manage health checkup details
- **Test Results**: Track various health test results (Blood Pressure, Sugar, Cholesterol, etc.)
- **Health Reports**: Generate comprehensive health reports with trends and alerts
- **Alerts System**: Automatic alerts for overdue checkups
- **Responsive UI**: Modern, user-friendly interface with HTML/CSS/JavaScript

## 🛠️ Tech Stack

### Backend
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Spring Web**
- **MySQL Database**
- **Lombok**
- **Maven**

### Frontend
- **HTML5**
- **CSS3**
- **JavaScript (Vanilla)**

## 📋 Prerequisites

Before running this application, ensure you have:

1. **Java 17** or higher installed
2. **MySQL 8.0** or higher installed and running
3. **Maven 3.6+** installed
4. **Git** (optional, for version control)

## 🚀 Setup Instructions

### 1. Database Setup

#### Option A: Automatic Setup (Recommended)
The application will automatically create the database when you run it for the first time. Just ensure MySQL is running.

#### Option B: Manual Setup
If you prefer to set up the database manually with sample data:

```bash
# Login to MySQL
mysql -u root -p

# Run the schema file
source database/schema.sql
```

### 2. Configure Database Connection

Edit `src/main/resources/application.properties` and update the database credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/health_tracker_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 3. Build and Run the Application

#### Using Maven:

```bash
# Navigate to project directory
cd HealthTrackerApp

# Clean and build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

#### Using IDE (IntelliJ IDEA / Eclipse):

1. Import the project as a Maven project
2. Wait for dependencies to download
3. Run `HealthTrackerApplication.java` as a Java Application

### 4. Access the Application

Once the application starts successfully, open your web browser and navigate to:

```
http://localhost:8080
```

You should see the Health Tracker Dashboard!

## 📁 Project Structure

```
HealthTrackerApp/
├── src/
│   ├── main/
│   │   ├── java/com/healthtracker/
│   │   │   ├── controller/          # REST Controllers
│   │   │   │   ├── UserController.java
│   │   │   │   ├── CheckupController.java
│   │   │   │   ├── TestResultController.java
│   │   │   │   ├── ReportController.java
│   │   │   │   └── HomeController.java
│   │   │   ├── service/             # Business Logic
│   │   │   │   ├── UserService.java
│   │   │   │   ├── CheckupService.java
│   │   │   │   ├── TestResultService.java
│   │   │   │   └── ReportService.java
│   │   │   ├── repository/          # Data Access Layer
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── CheckupRepository.java
│   │   │   │   └── TestResultRepository.java
│   │   │   ├── model/               # Entity Classes
│   │   │   │   ├── User.java
│   │   │   │   ├── Checkup.java
│   │   │   │   └── TestResult.java
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   │   ├── UserDTO.java
│   │   │   │   ├── CheckupDTO.java
│   │   │   │   ├── TestResultDTO.java
│   │   │   │   └── HealthReportDTO.java
│   │   │   └── HealthTrackerApplication.java
│   │   └── resources/
│   │       ├── static/              # Frontend Files
│   │       │   ├── index.html
│   │       │   ├── users.html
│   │       │   ├── checkups.html
│   │       │   ├── reports.html
│   │       │   ├── css/
│   │       │   │   └── style.css
│   │       │   └── js/
│   │       │       ├── dashboard.js
│   │       │       ├── users.js
│   │       │       ├── checkups.js
│   │       │       └── reports.js
│   │       └── application.properties
├── database/
│   └── schema.sql                   # Database Schema & Sample Data
├── pom.xml                          # Maven Configuration
└── README.md
```

## 🔌 API Endpoints

### Users
- `POST /api/users` - Create a new user
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Checkups
- `POST /api/checkups` - Create a new checkup
- `GET /api/checkups` - Get all checkups
- `GET /api/checkups/user/{id}` - Get checkups by user ID
- `GET /api/checkups/{id}` - Get checkup by ID
- `PUT /api/checkups/{id}` - Update checkup
- `DELETE /api/checkups/{id}` - Delete checkup

### Test Results
- `POST /api/testresults` - Create a new test result
- `GET /api/testresults/checkup/{id}` - Get test results by checkup ID
- `GET /api/testresults/user/{userId}/test/{testName}` - Get test trends
- `PUT /api/testresults/{id}` - Update test result
- `DELETE /api/testresults/{id}` - Delete test result

### Reports
- `GET /api/reports/user/{id}` - Generate health report for user
- `GET /api/reports/alerts` - Get all checkup alerts

## 💡 Usage Guide

### 1. Add a New User
1. Navigate to the **Users** page
2. Click **"+ Add New User"**
3. Fill in the user details (Name, Email, Contact)
4. Click **"Save User"**

### 2. Record a Health Checkup
1. Navigate to the **Checkups** page
2. Click **"+ Add New Checkup"**
3. Select the user, enter checkup date, doctor, clinic, and notes
4. Click **"Save Checkup"**

### 3. Add Test Results
1. On the **Checkups** page, click **"View Tests"** for a checkup
2. Click **"+ Add Test Result"**
3. Enter test name, result value, normal range, and remarks
4. Click **"Save Test Result"**

### 4. Generate Health Report
1. Navigate to the **Reports** page
2. Select a user from the dropdown
3. View comprehensive health report with trends and alerts

## 🎨 Screenshots

The application features:
- Modern gradient design with purple theme
- Responsive layout for all screen sizes
- Interactive tables and forms
- Real-time data updates
- Alert notifications

## 🔧 Troubleshooting

### Database Connection Issues
- Ensure MySQL is running
- Verify database credentials in `application.properties`
- Check if port 3306 is available

### Port Already in Use
If port 8080 is already in use, change it in `application.properties`:
```properties
server.port=8081
```

### Build Failures
- Ensure Java 17 is installed: `java -version`
- Clear Maven cache: `mvn clean`
- Update dependencies: `mvn clean install -U`

## 📝 Future Enhancements

- User authentication and authorization
- Email/SMS notifications for checkup reminders
- PDF export for health reports
- Data visualization with charts
- Mobile application
- Lab report file uploads

## 👨‍💻 Developer

Created as a Campus/Personal Health Management System project.

## 📄 License

This project is open source and available for educational purposes.

---

**Happy Health Tracking! 🏥💚**


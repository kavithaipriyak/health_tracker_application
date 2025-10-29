# Useful Commands - Health Tracker Application

## 🚀 Running the Application

### Start the Application
```bash
mvn spring-boot:run
```

### Build the Application
```bash
mvn clean install
```

### Run with specific profile
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### Package as JAR
```bash
mvn clean package
java -jar target/health-tracker-app-1.0.0.jar
```

## 🗄️ Database Commands

### Login to MySQL
```bash
mysql -u root -p
```

### Create Database
```sql
CREATE DATABASE health_tracker_db;
USE health_tracker_db;
```

### Run Schema File
```bash
mysql -u root -p < database/schema.sql
```

### View Tables
```sql
SHOW TABLES;
```

### View Table Structure
```sql
DESCRIBE users;
DESCRIBE checkups;
DESCRIBE test_results;
```

### View All Data
```sql
SELECT * FROM users;
SELECT * FROM checkups;
SELECT * FROM test_results;
```

### Clear All Data (Keep Tables)
```sql
DELETE FROM test_results;
DELETE FROM checkups;
DELETE FROM users;
```

### Drop Database (Complete Reset)
```sql
DROP DATABASE health_tracker_db;
```

## 🧪 Testing API Endpoints

### Using cURL

#### Get All Users
```bash
curl http://localhost:8080/api/users
```

#### Create User
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"John Doe\",\"email\":\"john@example.com\",\"contactNo\":\"1234567890\"}"
```

#### Get User by ID
```bash
curl http://localhost:8080/api/users/1
```

#### Update User
```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"John Updated\",\"contactNo\":\"9876543210\"}"
```

#### Delete User
```bash
curl -X DELETE http://localhost:8080/api/users/1
```

#### Create Checkup
```bash
curl -X POST http://localhost:8080/api/checkups \
  -H "Content-Type: application/json" \
  -d "{\"userId\":1,\"checkupDate\":\"2024-01-15\",\"doctorName\":\"Dr. Smith\",\"clinicName\":\"City Clinic\",\"notes\":\"Regular checkup\"}"
```

#### Get Checkups by User
```bash
curl http://localhost:8080/api/checkups/user/1
```

#### Create Test Result
```bash
curl -X POST http://localhost:8080/api/testresults \
  -H "Content-Type: application/json" \
  -d "{\"checkupId\":1,\"testName\":\"Blood Pressure\",\"resultValue\":\"120/80\",\"normalRange\":\"90-120/60-80\",\"remarks\":\"Normal\"}"
```

#### Get Test Results by Checkup
```bash
curl http://localhost:8080/api/testresults/checkup/1
```

#### Generate Health Report
```bash
curl http://localhost:8080/api/reports/user/1
```

#### Get All Alerts
```bash
curl http://localhost:8080/api/reports/alerts
```

## 🔍 Maven Commands

### Clean Project
```bash
mvn clean
```

### Compile
```bash
mvn compile
```

### Run Tests
```bash
mvn test
```

### Skip Tests
```bash
mvn clean install -DskipTests
```

### Update Dependencies
```bash
mvn clean install -U
```

### Show Dependency Tree
```bash
mvn dependency:tree
```

### Check for Updates
```bash
mvn versions:display-dependency-updates
```

## 🐛 Debugging Commands

### Check Java Version
```bash
java -version
```

### Check Maven Version
```bash
mvn -version
```

### Check MySQL Status (Windows)
```bash
net start | find "MySQL"
```

### Check MySQL Status (Linux/Mac)
```bash
sudo systemctl status mysql
```

### Start MySQL (Windows)
```bash
net start MySQL80
```

### Start MySQL (Linux/Mac)
```bash
sudo systemctl start mysql
```

### View Application Logs
The logs will appear in the console where you run `mvn spring-boot:run`

### Check Port Usage (Windows)
```bash
netstat -ano | findstr :8080
```

### Check Port Usage (Linux/Mac)
```bash
lsof -i :8080
```

### Kill Process on Port (Windows)
```bash
taskkill /PID <PID> /F
```

### Kill Process on Port (Linux/Mac)
```bash
kill -9 <PID>
```

## 📊 Useful SQL Queries

### Count Records
```sql
SELECT COUNT(*) FROM users;
SELECT COUNT(*) FROM checkups;
SELECT COUNT(*) FROM test_results;
```

### Get User with Checkup Count
```sql
SELECT u.user_id, u.name, COUNT(c.checkup_id) as checkup_count
FROM users u
LEFT JOIN checkups c ON u.user_id = c.user_id
GROUP BY u.user_id, u.name;
```

### Get Recent Checkups
```sql
SELECT c.*, u.name as user_name
FROM checkups c
JOIN users u ON c.user_id = u.user_id
ORDER BY c.checkup_date DESC
LIMIT 10;
```

### Get Test Results with Checkup Info
```sql
SELECT t.*, c.checkup_date, u.name as user_name
FROM test_results t
JOIN checkups c ON t.checkup_id = c.checkup_id
JOIN users u ON c.user_id = u.user_id
ORDER BY c.checkup_date DESC;
```

### Find Users Without Checkups
```sql
SELECT u.*
FROM users u
LEFT JOIN checkups c ON u.user_id = c.user_id
WHERE c.checkup_id IS NULL;
```

### Get Test Trends for Specific User
```sql
SELECT c.checkup_date, t.test_name, t.result_value, t.remarks
FROM test_results t
JOIN checkups c ON t.checkup_id = c.checkup_id
WHERE c.user_id = 1 AND t.test_name = 'Blood Pressure'
ORDER BY c.checkup_date;
```

## 🔧 Configuration Changes

### Change Server Port
Edit `src/main/resources/application.properties`:
```properties
server.port=8081
```

### Change Database Name
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/my_health_db?createDatabaseIfNotExist=true
```

### Enable Debug Logging
```properties
logging.level.com.healthtracker=DEBUG
```

### Disable Auto DDL
```properties
spring.jpa.hibernate.ddl-auto=none
```

## 📦 Deployment Commands

### Create Executable JAR
```bash
mvn clean package -DskipTests
```

### Run JAR File
```bash
java -jar target/health-tracker-app-1.0.0.jar
```

### Run with Custom Port
```bash
java -jar target/health-tracker-app-1.0.0.jar --server.port=8081
```

### Run with External Config
```bash
java -jar target/health-tracker-app-1.0.0.jar --spring.config.location=file:./application.properties
```

## 🌐 Browser URLs

- **Dashboard:** http://localhost:8080/
- **Users:** http://localhost:8080/users.html
- **Checkups:** http://localhost:8080/checkups.html
- **Reports:** http://localhost:8080/reports.html
- **API Base:** http://localhost:8080/api/

## 💡 Quick Tips

1. **Always start MySQL before running the application**
2. **Check logs for any errors during startup**
3. **Use Postman or cURL to test API endpoints**
4. **Clear browser cache if frontend changes don't appear**
5. **Use Maven clean if you encounter build issues**

---

**Keep this file handy for quick reference! 📚**


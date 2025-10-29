# Quick Start Guide - Health Tracker Application

## ⚡ Quick Setup (5 Minutes)

### Step 1: Install Prerequisites

1. **Install Java 17**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version`

2. **Install MySQL**
   - Download from: https://dev.mysql.com/downloads/mysql/
   - During installation, set root password (remember this!)
   - Start MySQL service

3. **Install Maven** (if not already installed)
   - Download from: https://maven.apache.org/download.cgi
   - Verify installation: `mvn -version`

### Step 2: Configure Database

1. Open `src/main/resources/application.properties`
2. Update the MySQL password:
   ```properties
   spring.datasource.password=YOUR_MYSQL_ROOT_PASSWORD
   ```

### Step 3: Run the Application

Open terminal/command prompt in the project directory and run:

```bash
mvn spring-boot:run
```

Wait for the message:
```
Health Tracker Application Started!
Access the application at: http://localhost:8080
```

### Step 4: Access the Application

Open your browser and go to:
```
http://localhost:8080
```

## 🎯 First Steps

### 1. Add Your First User
- Click on **"Users"** in the navigation
- Click **"+ Add New User"**
- Fill in:
  - Name: John Doe
  - Email: john@example.com
  - Contact: 1234567890
- Click **"Save User"**

### 2. Record a Checkup
- Click on **"Checkups"** in the navigation
- Click **"+ Add New Checkup"**
- Select the user you just created
- Enter today's date
- Fill in doctor and clinic details
- Click **"Save Checkup"**

### 3. Add Test Results
- In the checkups table, click **"View Tests"**
- Click **"+ Add Test Result"**
- Add a test (e.g., Blood Pressure: 120/80)
- Click **"Save Test Result"**

### 4. View Health Report
- Click on **"Reports"** in the navigation
- Select your user from the dropdown
- View the comprehensive health report!

## 🔧 Common Issues & Solutions

### Issue: "Port 8080 already in use"
**Solution:** Change the port in `application.properties`:
```properties
server.port=8081
```
Then access at: `http://localhost:8081`

### Issue: "Cannot connect to database"
**Solutions:**
1. Ensure MySQL is running
2. Check username/password in `application.properties`
3. Verify MySQL is running on port 3306

### Issue: "Build failed"
**Solution:** Clean and rebuild:
```bash
mvn clean install
```

## 📊 Sample Data

To load sample data, run the SQL script:

```bash
mysql -u root -p < database/schema.sql
```

This will create:
- 3 sample users
- 4 sample checkups
- Multiple test results

## 🎨 Application Features

### Dashboard
- View total users, checkups, and tests
- See health alerts
- Quick access to recent users

### Users Management
- Add new users
- View all users
- Delete users

### Checkups Management
- Record health checkups
- Add test results for each checkup
- Filter checkups by user
- View test history

### Reports
- Generate comprehensive health reports
- View test trends over time
- Get checkup alerts and recommendations

## 📱 Navigation

- **Dashboard** - Overview and statistics
- **Users** - Manage users
- **Checkups** - Record and view checkups
- **Reports** - Generate health reports

## 💡 Tips

1. **Regular Checkups**: Record checkups every 3-6 months
2. **Complete Test Data**: Always add test results after recording a checkup
3. **Monitor Trends**: Use the Reports page to track health trends
4. **Alerts**: Check dashboard regularly for checkup reminders

## 🆘 Need Help?

- Check the full README.md for detailed documentation
- Review the API endpoints for integration
- Check application logs in the console

## 🚀 Next Steps

1. Customize the application for your needs
2. Add more test types
3. Explore the REST API endpoints
4. Consider adding authentication

---

**Enjoy using Health Tracker! 🏥💚**


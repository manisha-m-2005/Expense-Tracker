# Expense Tracker (Spring Boot + MySQL + HTML/CSS/JS)

## Quick start
1. Install JDK 17+, Maven, MySQL, and VS Code (with "Extension Pack for Java" and "Live Server").
2. Create the database: run `database.sql` in MySQL Workbench (or just: CREATE DATABASE expense_tracker;).
3. Open `backend/src/main/resources/application.properties` and change
   YOUR_MYSQL_USERNAME and YOUR_MYSQL_PASSWORD.
4. Start the backend:
       cd backend
       mvn spring-boot:run
   Wait for "Started ExpenseTrackerApplication". Check http://localhost:8080/api/expenses
5. Open the `frontend` folder in VS Code, right-click index.html -> "Open with Live Server".
   The site opens at http://127.0.0.1:5500/index.html

## Remove sample data
Set app.load-sample-data=false in application.properties, and run DELETE FROM expenses; in MySQL
(or click Delete on each row).

## Common errors
- Access denied for user      -> wrong username/password in application.properties
- Unknown database            -> run CREATE DATABASE expense_tracker;
- Communications link failure -> MySQL service is not running
- 'mvn' not recognized        -> add Maven's bin folder to PATH, reopen VS Code
- Port 8080 in use            -> change server.port and API_URL in frontend/script.js
- CORS error                  -> open the frontend through Live Server, not by double-clicking the file

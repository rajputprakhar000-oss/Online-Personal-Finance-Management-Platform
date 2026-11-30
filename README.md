# Online Personal Finance Management Platform

A Java web application prototype for recording income and expenses and laying the groundwork for monthly budgeting and financial reports.

## Technology
- Java 11
- Java Servlet 4.0 and JSP
- JDBC
- MySQL 8
- Maven
- HTML and CSS (responsive layout)

## Current Review 1 scope
- Project structure separated into controller, DAO, model and utility packages.
- Relational database design for users, transactions and budgets.
- JDBC connection utility.
- Transaction model and DAO using `PreparedStatement`.
- Servlet endpoint to validate and save a transaction.
- Responsive JSP form.

## Requirements
- JDK 11+
- Apache Tomcat 9
- MySQL 8+
- Maven 3.6+

## Setup
1. Create the database by running `database.sql` in MySQL Workbench or the MySQL command line.
2. Open `src/main/java/com/finance/util/DBConnection.java` and replace `YOUR_MYSQL_PASSWORD` with your local MySQL password. Do not commit real passwords to a public repository.
3. Build the WAR: `mvn clean package`.
4. Deploy `target/finance.war` to Tomcat 9.
5. Start Tomcat and open `http://localhost:8080/finance/`.

## Database design
- `users`: one row per registered user.
- `transactions`: each income/expense entry belongs to one user.
- `budgets`: monthly category limit for each user.
- Foreign keys connect transactions and budgets to users.

## Important prototype note
This is a Review 1 foundation, not a production-ready finance product. Authentication, password hashing, session-based user identification, transaction listing, reports, and budget CRUD are planned next. For the current demo, enter an existing `user_id` in the transaction form; create a test user manually in MySQL first:
`INSERT INTO users(full_name,email,password_hash) VALUES ('Demo User','demo@example.com','demo-hash');`

## Suggested next milestones
1. Registration/login with secure password hashing and sessions.
2. List, edit and delete transactions.
3. Monthly budget management and spending alerts.
4. Dashboard summaries and charts.
5. Automated tests and deployment configuration.

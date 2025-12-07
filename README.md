\# User Management Application



A secure, production-ready user management system with role-based access control, BCrypt password hashing, and JDBC connection pooling.



\## 📋 Features Implemented



\### ✅ Core Functionality

\- User authentication and authorization

\- Role-based access control (Admin vs Regular User)

\- User profile management structure

\- Session-based login/logout



\### ✅ Security

\- \*\*BCrypt password hashing\*\* for secure password storage

\- Password salt generation and verification

\- Secure database credentials management

\- Protected endpoints with authentication



\### ✅ Performance \& Monitoring

\- \*\*JDBC Connection Pooling\*\* with HikariCP

\- Database query optimization

\- Error logging and monitoring

\- Efficient resource management



\### ✅ Deployment

\- Maven-based build system

\- WAR file packaging

\- Tomcat server deployment ready

\- Cloud deployment configuration (Render.com)



\## 🛠️ Technology Stack



\- \*\*Backend:\*\* Java 8, Servlets, JSP

\- \*\*Database:\*\* MySQL with BCrypt support

\- \*\*Security:\*\* BCrypt password hashing

\- \*\*Performance:\*\* HikariCP Connection Pool

\- \*\*Build:\*\* Apache Maven

\- \*\*Server:\*\* Apache Tomcat 9

\- \*\*Cloud:\*\* Render.com ready



\## 🗄️ Database Schema



The database uses BCrypt for password hashing (60-character hashes). See full schema in `database/schema.sql`.



```sql

CREATE TABLE users (

&nbsp;   id INT PRIMARY KEY AUTO\_INCREMENT,

&nbsp;   username VARCHAR(50) UNIQUE NOT NULL,

&nbsp;   password\_hash VARCHAR(255) NOT NULL, -- BCrypt hashes

&nbsp;   email VARCHAR(100),

&nbsp;   full\_name VARCHAR(100),

&nbsp;   is\_admin BOOLEAN DEFAULT FALSE,

&nbsp;   active BOOLEAN DEFAULT TRUE,

&nbsp;   created\_at TIMESTAMP DEFAULT CURRENT\_TIMESTAMP,

&nbsp;   updated\_at TIMESTAMP DEFAULT CURRENT\_TIMESTAMP ON UPDATE CURRENT\_TIMESTAMP

);


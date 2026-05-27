# Attendance Management System

A RESTful API built with Spring Boot for managing attendance records with full CRUD operations.

## Tech Stack

- **Java** 17
- **Spring Boot** 4.0.6
- **Spring Data JPA**
- **Spring Web MVC**
- **MySQL**
- **Maven**

## Project Structure

```
src/
└── main/
    ├── java/com/example/ams/
    │   ├── controller/       # REST Controllers
    │   ├── entity/           # Entity & Response classes
    │   ├── exception/        # Custom Exception Handling
    │   ├── repository/       # JPA Repositories
    │   ├── service/          # Business Logic
    │   └── AttendanceManagementSystemApplication.java
    └── resources/
        └── application.properties
```

## Prerequisites

- Java 17+
- MySQL 8+
- Maven 3+
- Postman (for API testing)

## Setup & Installation

**1. Clone the repository**
```bash
git clone https://github.com/AJAY010804/AttendanceManagementSystem.git
cd AttendanceManagementSystem
```

**2. Create MySQL Database**
```sql
CREATE DATABASE attendance_db;
```

**3. Configure Environment Variables**

Set the following environment variables on your system:
```
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
```

Or update `application.properties` directly (not recommended for production):
```properties
spring.datasource.username=root
spring.datasource.password=yourpassword
```

**4. Run the Application**
```bash
mvn spring-boot:run
```

The server will start at `http://localhost:8080`

## API Endpoints

### Base URL: `http://localhost:8080/attendance`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/attendance/mark-attendance` | Mark a new attendance record |
| PUT | `/attendance/update-attendance/{id}` | Update an existing attendance record |
| GET | `/attendance/find-attendance-records-by/{id}` | Find attendance record by ID |
| GET | `/attendance/view-attendance-by-date?date=yyyy-mm-dd` | View all attendance by date |
| GET | `/attendance` | View all attendance records |
| DELETE | `/attendance/delete-records/{id}` | Delete an attendance record by ID |

---

### Mark Attendance

**POST** `/attendance/mark-attendance`

Request Body:
```json
{
    "name": "Ajay",
    "status": "Present",
    "remarks": "On time"
}
```

Response (201 Created):
```json
{
    "statusCode": 201,
    "message": "Attendance Marked Successfully",
    "data": {
        "id": 1,
        "name": "Ajay",
        "status": "Present",
        "remarks": "On time",
        "date": "2025-01-01"
    }
}
```

---

### Update Attendance

**PUT** `/attendance/update-attendance/{id}`

Request Body:
```json
{
    "name": "Ajay",
    "status": "Absent",
    "remarks": "Sick leave"
}
```

Response (200 OK):
```json
{
    "statusCode": 200,
    "message": "Attendance Updated Successfully",
    "data": {
        "id": 1,
        "name": "Ajay",
        "status": "Absent",
        "remarks": "Sick leave",
        "date": "2025-01-01"
    }
}
```

---

### Find Attendance by ID

**GET** `/attendance/find-attendance-records-by/{id}`

Response (200 OK):
```json
{
    "statusCode": 200,
    "message": "Attendance Records Found",
    "data": {
        "id": 1,
        "name": "Ajay",
        "status": "Present",
        "remarks": "On time",
        "date": "2025-01-01"
    }
}
```

---

### View Attendance by Date

**GET** `/attendance/view-attendance-by-date?date=2025-01-01`

Response (200 OK):
```json
{
    "statusCode": 200,
    "message": "Attendance found in the date of : 2025-01-01",
    "data": [
        {
            "id": 1,
            "name": "Ajay",
            "status": "Present",
            "remarks": "On time",
            "date": "2025-01-01"
        }
    ]
}
```

---

### View All Records

**GET** `/attendance`

Response (200 OK):
```json
{
    "statusCode": 200,
    "message": "Attendance Record Found",
    "data": [...]
}
```

---

### Delete Attendance Record

**DELETE** `/attendance/delete-records/{id}`

Response (200 OK):
```json
{
    "statusCode": 200,
    "message": "Success",
    "data": "Attendance Deleted Successfully"
}
```

---

## Exception Handling

The API returns proper error responses when a record is not found:

```json
{
    "statusCode": 404,
    "message": "1 Entered Id Is Wrong !",
    "data": null
}
```

## Database Configuration

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/attendance_db?createDatabaseIfNotExist=true
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

> Note: `createDatabaseIfNotExist=true` will automatically create the database if it doesn't exist.

## Testing with Postman

1. Open Postman
2. Set the correct HTTP method
3. Enter the URL: `http://localhost:8080/attendance/...`
4. Go to **Body** → select **raw** → select **JSON**
5. Enter the request body and click **Send**

---

<p align="center"><i>"The secret of getting ahead is getting started." — Mark Twain</i></p>

<p align="center">Made with ❤️</p>

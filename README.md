# Employee Registration System

A complete Spring Boot application for employee registration with authentication and CRUD operations.

## Features

- **Authentication**
  - User signup with name, employee ID, password confirmation, and office email
  - User login with employee ID and password
  - JWT token-based authentication
  - Password encryption using BCrypt

- **CRUD Operations**
  - Create new employee records
  - Read employee details
  - Update employee information
  - Delete employee records (soft delete and permanent delete)
  - Search employees by name

- **Security**
  - JWT token validation
  - Role-based access control
  - CORS configuration
  - Password encryption

## Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

## Database Setup

1. Create a MySQL database:
```sql
CREATE DATABASE employee_db;
```

2. Update `application.yml` with your database credentials:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/employee_db
    username: root
    password: your_password
```

## Installation & Setup

1. Clone the repository:
```bash
git clone https://github.com/altab01/employee-registration.git
cd employee-registration
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Authentication Endpoints

#### Signup
- **POST** `/api/auth/signup`
- **Request Body**:
```json
{
  "name": "John Doe",
  "employeeId": "EMP001",
  "passwordConfirmation": "EMP001",
  "officeEmail": "john.doe@company.com"
}
```
- **Response**:
```json
{
  "success": true,
  "message": "Signup successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "employeeId": 1,
    "name": "John Doe"
  }
}
```

#### Login
- **POST** `/api/auth/login`
- **Request Body**:
```json
{
  "employeeId": "EMP001",
  "password": "EMP001"
}
```
- **Response**:
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "employeeId": 1,
    "name": "John Doe"
  }
}
```

### Employee CRUD Endpoints

#### Get All Employees
- **GET** `/api/employees`
- **Headers**: `Authorization: Bearer <token>`
- **Response**: List of all active employees

#### Get Employee by ID
- **GET** `/api/employees/{id}`
- **Headers**: `Authorization: Bearer <token>`
- **Response**: Employee details

#### Get Employee by Employee ID
- **GET** `/api/employees/id/{employeeId}`
- **Headers**: `Authorization: Bearer <token>`
- **Response**: Employee details

#### Search Employees by Name
- **GET** `/api/employees/search?name=John`
- **Headers**: `Authorization: Bearer <token>`
- **Response**: List of employees matching the search criteria

#### Update Employee
- **PUT** `/api/employees/{id}`
- **Headers**: `Authorization: Bearer <token>`
- **Request Body**:
```json
{
  "name": "Jane Doe",
  "officeEmail": "jane.doe@company.com"
}
```
- **Response**: Updated employee details

#### Delete Employee (Soft Delete)
- **DELETE** `/api/employees/{id}`
- **Headers**: `Authorization: Bearer <token>`
- **Response**: Success message

#### Permanently Delete Employee
- **DELETE** `/api/employees/{id}/permanent`
- **Headers**: `Authorization: Bearer <token>`
- **Response**: Success message

## Project Structure

```
src/main/java/com/employee/
├── config/
│   └── SecurityConfig.java
├── controller/
│   ├── AuthController.java
│   └── EmployeeController.java
├── dto/
│   ├── ApiResponse.java
│   ├── AuthRequest.java
│   ├── AuthResponse.java
│   ├── EmployeeDTO.java
│   └── SignupRequest.java
├── entity/
│   └── Employee.java
├── repository/
│   └── EmployeeRepository.java
├── security/
│   ├── JwtAuthenticationFilter.java
│   └── JwtTokenProvider.java
├── service/
│   ├── AuthService.java
│   └── EmployeeService.java
└── EmployeeRegistrationApplication.java
```

## Testing the API

You can test the API using Postman or curl:

### Signup Example:
```bash
curl -X POST http://localhost:8080/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "employeeId": "EMP001",
    "passwordConfirmation": "EMP001",
    "officeEmail": "john.doe@company.com"
  }'
```

### Login Example:
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "employeeId": "EMP001",
    "password": "EMP001"
  }'
```

### Get All Employees Example:
```bash
curl -X GET http://localhost:8080/api/employees \
  -H "Authorization: Bearer <your_token_here>"
```

## Security Notes

1. **Change JWT Secret**: Update the `jwt.secret` in `application.yml` with a strong, random secret key
2. **Password Encoding**: Passwords are encrypted using BCrypt
3. **CORS**: Configure CORS origins as needed for your frontend
4. **Database Credentials**: Never commit real database credentials; use environment variables

## Future Enhancements

- Add role-based access control (RBAC)
- Implement email verification
- Add password reset functionality
- Implement rate limiting
- Add API documentation with Swagger/OpenAPI
- Add unit and integration tests
- Implement logging and monitoring

## License

MIT License

## Support

For issues and questions, please create an issue in the repository.
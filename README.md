# 🧑‍💼 Employee Management System (Console Based - Spring Boot + JPA)

A **console-based Java application** built using **Spring Boot** and **Spring Data JPA** for managing employee records efficiently.  
This project demonstrates CRUD operations (Create, Read, Update, Delete) with MySQL database integration.


## 🚀 Features

✅ Add new employees  
✅ View all employees  
✅ Update existing employee details  
✅ Delete an employee record  
✅ Search employee by ID or Name  
✅ Uses Spring Boot, Spring Data JPA, and MySQL  
✅ Console-based menu for easy navigation  

---

## 🏗️ Tech Stack

| Layer | Technology |
|-------|-------------|
| **Language** | Java 17+ |
| **Framework** | Spring Boot |
| **ORM** | Spring Data JPA (Hibernate) |
| **Database** | MySQL |
| **Build Tool** | Maven |
| **IDE** | Eclipse / IntelliJ IDEA |

---

## 🧩 Project Structure

EmployeeManagementSystem/
├── src/
│ ├── main/
│ │ ├── java/com/example/ems/
│ │ │ ├── entity/Employee.java
│ │ │ ├── repository/EmployeeRepository.java
│ │ │ ├── service/EmployeeService.java
│ │ │ ├── controller/EmployeeController.java
│ │ │ └── EmployeeManagementApplication.java
│ │ └── resources/
│ │ ├── application.properties
│ │ └── data.sql
├── pom.xml
├── README.md
└── .gitignore


---

## ⚙️ Configuration

Update your `src/main/resources/application.properties` file with your MySQL credentials:

```properties
spring.application.name=EmployeeManagementSystem
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=root123
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true


##  Clone the repository

git clone https://github.com/your-username/EmployeeManagementSystem.git
cd EmployeeManagementSystem



## Build the project

mvn clean install


## Run the Application

mvn spring-boot:run


## Console Menu Example

===============================
 Employee Management System
===============================
1. Add Employee
2. View All Employees
3. Update Employee
4. Delete Employee
5. Search Employee by ID
6. Exit
Enter your choice: 

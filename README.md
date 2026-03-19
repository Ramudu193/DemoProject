# Spring Boot Student Details with Address Project

## 📌 Project Description

This project is a basic Spring Boot practice application created to store student details and automatically fetch the student address from the database.

The project demonstrates how to use Hibernate / JPA relationship mapping to connect multiple entities and retrieve related data automatically.

This project is created while learning Spring Boot, Hibernate, and backend development.

---

## 🚀 Features

- Store student details
- Store student address
- Automatically fetch address with student
- Entity relationship mapping
- Hibernate JPA annotations
- MySQL database connection
- Backend practice project

---

## 🛠 Technologies Used

- Java
- Spring Boot
- Hibernate
- Spring Data JPA
- MySQL
- Maven

---

## 📂 Concept Used

- Entity Mapping
- Relationship Mapping
- One-To-One / One-To-Many (based on project)
- @Entity
- @Id
- @GeneratedValue
- @OneToOne / @OneToMany
- @JoinColumn
- @Column

---

## 📂 Example Concept

Student → Address

One student has one address  
When student is fetched, address is fetched automatically.

Example:

```java
@Entity
public class Student {

    @Id
    @GeneratedValue
    int id;

    String name;

    @OneToOne
    Address address;

}
```

```java
@Entity
public class Address {

    @Id
    @GeneratedValue
    int id;

    String city;
    String state;

}
```

---

## 📂 Project Structure

```
student-address-project/
│
├── entity/
│   ├── Student.java
│   ├── Address.java
│
├── repository/
│
├── controller/
│
├── service/
│
├── application.properties
│
└── README.md
```

---

## ▶ How to Run

1. Open project in IDE

- Spring Tool Suite
- IntelliJ
- VS Code

2. Configure database

```
spring.datasource.url=jdbc:mysql://localhost:3306/dbname
spring.datasource.username=root
spring.datasource.password=****
spring.jpa.hibernate.ddl-auto=update
```

3. Run main class

```
SpringBootApplication.java
```

4. Test API

```
http://localhost:8080
```

---

## 🎯 Learning Purpose

- Learn Spring Boot basics
- Learn Hibernate mapping
- Learn entity relationships
- Learn automatic data fetching
- Practice backend development

---

## 👨‍💻 Author

Ramudu Gurrapu  
Java Full Stack Developer  
GitHub: https://github.com/Ramudu193  
Email: gurrapuramudu11@gmail.com

---

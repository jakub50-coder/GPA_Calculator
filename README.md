# GPA Calculator API
An API built with Spring Boot manages students, semesters, courses, and GPA Calculations

## Features
- Add, view, and delete students
- Add semesters and courses per student
- Calculate semester GPA and cumulative GPA
- Find the student with the highest GPA
- Error handling with custom exceptions

## Tech Stack
- Java 
- Spring Boot
- Spring Data JPA
- H2 database
- JUnit and MockMvc
- Jackson for JSON

  ## API will be available at: http://localhost:8080/api
  ## API Endpoints
  - POST    /students                                           Create a student
  - GET     /students                                           List all students
  - GET     /students/{id}                                      Get student by id
  - GET     /students/{id}/gpa                                  Get cumulative GPA
  - GET     /students/{studentId}/semester/{semesterID}/gpa     Get semester GPA
  - GET    /students/highestGPA                                 Get top student
  - Delete /students/{id}                                       Delete student

 ## Project structure
 src
├── main
│   ├── java/com/jakub/gpa_api
│   │   ├── controller
│   │   ├── entity
│   │   ├── exception
│   │   └── service
│   └── resources
└── test
    ├── StudentIntegrationTest.java
    ├── StudentTest.java
    └── SemesterTest.java

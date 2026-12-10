**Course Management REST API with ResponseEntity**
This project is a Spring Boot REST API developed to practice CRUD operations, HTTP status codes, 
and ResponseEntity integration.

The project demonstrates proper API design by returning meaningful HTTP status codes based on 
different business scenarios such as successful creation, duplicate records, resource retrieval, 
updates, and resource-not-found conditions.

**Features**

*✅ Create Course
*✅ Get All Courses
*✅ Get Course By ID
*✅ Update Course
*✅ Delete Course
*✅ Duplicate ID Validation
*✅ ResponseEntity Integration
*✅ HTTP Status Handling
*✅ Postman Tested

**Concepts Practiced**

*✅ Spring Boot Controllers
*✅ REST API Development
*✅ GET / POST / PUT / DELETE Operations
*✅ RequestBody
*✅ RequestParam
*✅ PathVariable
*✅ Java Collections (List<CourseManagement>)
*✅ Lambda Expressions (removeIf())
*✅ ResponseEntity
*✅ HTTP Status Codes
*✅ HttpStatus Enum
*✅ API Design Thinking

**ResponseEntity Usage**
This project makes use of Spring Boot's ResponseEntity class to provide meaningful responses to 
API consumers. Examples:
*200 OK → Successful request
*201 Created → Course created successfully
*404 Not Found → Course ID does not exist
*409 Conflict → Duplicate Course ID detected

**Technologies Used**
*Java 17
*Spring Boot
*Maven
*Postman
*REST APIs

**Sample API Endpoints****
*PUT /id
*DELETE /course/id
*GET /id?id=1
*POST /courses
*GET /courses")

Key Learning Outcome

**This project helped me understand:**
-Why ResponseEntity is used in Spring Boot
-When to use .body() vs .build()
-How HTTP status codes improve API communication
-The importance of returning appropriate responses to clients
-How REST APIs handle successful and failure scenarios

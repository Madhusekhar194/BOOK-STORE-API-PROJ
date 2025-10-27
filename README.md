BookStore Management System
----------------------------

Project Overview
A comprehensive full-stack web application for managing books and authors built with Spring Boot, Thymeleaf, and H2 database. This application provides complete CRUD operations through both a web interface and REST APIs.

Features
Complete CRUD operations for Books and Authors

RESTful APIs for programmatic access

Responsive Web UI with modern design

Search and Filter functionality

Pagination and Sorting

Form Validation

Database Management Console

API Documentation

Technology Stack
Backend
Java 17

Spring Boot 3.2.0

Spring Data JPA

H2 Database (In-memory)

Maven

Frontend
Thymeleaf Template Engine

HTML5

CSS3 with modern styling

Responsive Design

Project Structure
text
bookstore-api/
├── src/main/java/com/bookstore/
│   ├── entity/ (Book, Author)
│   ├── repository/ (BookRepository, AuthorRepository)
│   ├── controller/ (BookController, AuthorController, ViewController)
│   ├── config/ (DataLoader, SwaggerConfig)
│   └── dto/ (Data Transfer Objects)
├── src/main/resources/
│   ├── static/css/style.css
│   ├── templates/ (HTML files)
│   └── application.properties
└── pom.xml
Installation and Setup
Prerequisites
Java 17 or higher

Maven 3.6+

Git

Steps to Run
Clone the repository:

bash
git clone https://github.com/Madhusekhar194/BOOK-STORE-API-PROJ.git
cd BOOK-STORE-API-PROJ
Run the application:

bash
mvn spring-boot:run
Access the application:

Main Application: http://localhost:8081/books

API Documentation: http://localhost:8081/swagger-ui.html

Database Console: http://localhost:8081/h2-console

API Endpoints
Books API
GET /api/books - Get all books with pagination

GET /api/books/{id} - Get book by ID

POST /api/books - Create new book

PUT /api/books/{id} - Update book

DELETE /api/books/{id} - Delete book

GET /api/books/search - Search books by keyword

GET /api/books/filter/title - Filter by title

GET /api/books/filter/author - Filter by author name

GET /api/books/filter/price - Filter by price range

Authors API
GET /api/authors - Get all authors with pagination

GET /api/authors/{id} - Get author by ID

POST /api/authors - Create new author

PUT /api/authors/{id} - Update author

DELETE /api/authors/{id} - Delete author

GET /api/authors/search - Search authors by keyword

GET /api/authors/filter/name - Filter by name

Web UI Endpoints
GET /books - Books management page

GET /authors - Authors management page

GET /books/new - Add book form

GET /authors/new - Add author form

Database Configuration
The application uses H2 in-memory database with the following configuration:

Database URL: jdbc:h2:mem:bookstoredb

Username: sa

Password: (empty)

H2 Console: Enabled at /h2-console

Sample Data
The application automatically loads sample data on startup:

2 sample authors (John Doe, Jane Smith)

3 sample books covering Spring Boot, Java Programming, and REST API Design

Key Features Details
Frontend Features
Responsive design that works on desktop and mobile

Modern CSS with gradients and animations

Search functionality with real-time filtering

Pagination for large datasets

Sortable table columns

Form validation

Confirmation dialogs for delete operations

Backend Features
RESTful API design

JPA/Hibernate for database operations

Proper error handling

JSON serialization configuration

Circular reference prevention

Lazy loading configuration

Development
Building the Project
bash
mvn clean install
Running Tests
bash
mvn test
Code Structure
Entities: Book and Author with JPA annotations

Repositories: Spring Data JPA repositories with custom queries

Controllers: REST controllers and view controllers

Configuration: Application configuration and data loading

DTOs: Data transfer objects for API responses

Configuration
Key application properties in application.properties:

Server port: 8081

H2 database configuration

JPA and Hibernate settings

Thymeleaf template configuration

Jackson JSON serialization settings

Usage Examples
Using the Web Interface
Navigate to http://localhost:8081/books

Use the search box to find books

Apply filters by title, author, or price range

Click "Add New Book" to create new entries

Use edit/delete buttons for existing records

Using the REST API
bash
# Get all books
curl http://localhost:8081/api/books

# Create a new book
curl -X POST http://localhost:8081/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"New Book","isbn":"978-1234567890","description":"Book description","price":29.99,"publicationDate":"2024-01-01","author":{"id":1}}'

# Search books
curl http://localhost:8081/api/books/search?keyword=spring
Troubleshooting
Common Issues
Port 8081 already in use: Change server.port in application.properties

CSS not loading: Ensure style.css is in src/main/resources/static/css/

Database connection issues: Check H2 console at /h2-console

JSON serialization errors: Verify entity annotations

Logs
Check application logs for detailed error information. Logging level can be configured in application.properties.

Future Enhancements
User authentication and authorization

Image upload for book covers

Advanced search with full-text capabilities

Export functionality (PDF/Excel)

Email notifications

Docker containerization

Cloud deployment

Contributing
Fork the repository

Create a feature branch

Make your changes

Test thoroughly

Submit a pull request

License
This project is open source and available under the MIT License.

Contact
For questions or support, please contact the developer.

Version
Current Version: 1.0.0

Last Updated
October 2025


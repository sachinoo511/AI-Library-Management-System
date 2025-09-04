# AI-Powered Library Management System

A Library Management System built with Java Spring Boot, featuring an AI-powered recommendation engine.  
This system provides APIs to manage books, users, and borrowing history, while offering intelligent book recommendations.

---

## Features
- Manage books, users, and borrowing history
- AI-powered recommendation engine for book suggestions
- RESTful APIs for easy integration
- Search and filter books by title, author, or genre
- Track borrowed, returned, and overdue books
- Easy-to-deploy Spring Boot application

---

## Tech Stack
- Java
- Spring Boot
- Hibernate
- MySQL (or any SQL database)
- AI/ML for recommendation engine
- RESTful API
- Maven for dependency management

---

## Project Structure

![img.png](img.png)

---

## Installation and Setup

1. Clone the repository
   ```bash
   git clone https://github.com/sachinoo511/AI-Library-Management-System.git

2. Configure the database

Update application.properties in src/main/resources with your database details.

Example:

    spring.datasource.url=jdbc:mysql://localhost:3306/librarydb
    spring.datasource.username=root
    spring.datasource.password=yourpassword
    spring.jpa.hibernate.ddl-auto=update

3. Access the application

    The API will be available at http://localhost:8080.


# 📚 AI-Powered Library Management  API

A **Spring Boot**-based Library Management System that provides RESTful APIs to manage **Users**, **Categories**, **Publishers**, **Books**, **Authors**, and **Browsing History**.

---

## 🔑 Base URL



---

## 🗂️ Category API

| Method | Endpoint            | Description                     | Request Body                     | Response            |
|--------|--------------------|---------------------------------|----------------------------------|--------------------|
| GET    | `/category`        | Get all categories              | None                             | List of Categories |
| GET    | `/category/{id}`   | Get a category by ID            | None                             | Category Object    |
| POST   | `/category`        | Create a new category           | `{ "name": "Fiction" }`          | Category Object    |
| PUT    | `/category/{id}`   | Update a category by ID         | `{ "name": "Updated Name" }`     | Category Object    |
| DELETE | `/category/{id}`   | Delete a category by ID         | None                             | No Content (204)   |

---

## 👤 User API

| Method | Endpoint            | Description                     | Request Body                               | Response            |
|--------|--------------------|---------------------------------|--------------------------------------------|--------------------|
| POST   | `/users/create`    | Create a new user               | `{ "name": "John Doe", "email": "john@example.com" }` | User Object |
| GET    | `/users/{userId}`  | Get a user by ID                | None                                       | User Object / 404  |
| PUT    | `/users/{userId}`  | Update a user by ID             | `{ "name": "Updated Name" }`               | User Object / 404  |
| DELETE | `/users/{userId}`  | Delete a user by ID             | None                                       | No Content (204)   |

---

## 🏢 Publisher API

| Method | Endpoint               | Description                    | Request Body                               | Response            |
|--------|----------------------|--------------------------------|--------------------------------------------|--------------------|
| GET    | `/publisher`         | Get all publishers             | None                                       | List of Publishers |
| GET    | `/publisher/{id}`    | Get a publisher by ID          | None                                       | Publisher Object   |
| POST   | `/publisher/create`  | Create a new publisher         | `{ "name": "O'Reilly Media" }`             | Publisher Object   |
| PUT    | `/publisher/{id}`    | Update a publisher by ID       | `{ "name": "Updated Name" }`               | Publisher Object   |
| DELETE | `/publisher/{id}`    | Delete a publisher by ID       | None                                       | No Content (204)   |

---

## 📖 Book API

| Method | Endpoint             | Description                      | Request Body                                                                 | Response          |
|--------|---------------------|----------------------------------|------------------------------------------------------------------------------|------------------|
| GET    | `/books`            | Get all books                   | None                                                                         | List of Books    |
| GET    | `/books/{id}`       | Get a book by ID                | None                                                                         | Book Object      |
| POST   | `/books/create`     | Add a new book                  | `{ "title": "Book Title", "authorId": 1, "publisherId": 1, "categoryId": 2 }`| Book Object      |
| PUT    | `/books/{id}`       | Update a book by ID             | `{ "title": "Updated Book Title" }`                                          | Book Object      |
| DELETE | `/books/{id}`       | Delete a book by ID             | None                                                                         | No Content (204) |

---

## ✍️ Author API

| Method | Endpoint              | Description                    | Request Body                                         | Response          |
|--------|---------------------|-------------------------------|----------------------------------------------------|------------------|
| GET    | `/authors`          | Get all authors               | None                                               | List of Authors  |
| GET    | `/authors/{id}`     | Get an author by ID           | None                                               | Author Object    |
| POST   | `/authors/create`   | Add a new author              | `{ "name": "Author Name" }`                        | Author Object    |
| PUT    | `/authors/{id}`     | Update an author by ID        | `{ "name": "Updated Author" }`                     | Author Object    |
| DELETE | `/authors/{id}`     | Delete an author by ID        | None                                               | No Content (204) |

---

## 🕵️ Browsing History API

| Method | Endpoint                      | Description                                | Request Body                                      | Response                     |
|--------|-----------------------------|--------------------------------------------|---------------------------------------------------|-----------------------------|
| GET    | `/history`                  | Get all browsing history records           | None                                              | List of Browsing Records    |
| GET    | `/history/user/{userId}`    | Get browsing history for a specific user   | None                                              | List of Browsing Records    |
| POST   | `/history/add`              | Add a browsing history record              | `{ "userId": 1, "bookId": 3 }`                    | Browsing History Object     |
| DELETE | `/history/{id}`             | Delete a browsing history record by ID     | None                                              | No Content (204)            |

---

## ⚙️ HTTP Status Codes

| Status Code | Meaning                               |
|------------|---------------------------------------|
| 200 OK     | Request successful                     |
| 201 CREATED| Resource created successfully          |
| 204 NO CONTENT | Request successful, no response body |
| 404 NOT FOUND | Resource not found                   |
| 500 SERVER ERROR | Internal server error            |

---

## 📝 Notes
- All endpoints follow **REST principles**.
- All data is exchanged in **JSON** format.
- Always set request header: `Content-Type: application/json`.
- Replace `{id}` or `{userId}` with actual resource IDs.

---

## 🔥 Example `curl` Commands

    ```bash
      # Get all books
      curl -X GET http://localhost:8080/api/books
      
      # Create a new book
      curl -X POST http://localhost:8080/api/books/create \
           -H "Content-Type: application/json" \
           -d '{"title":"Java Basics","authorId":1,"publisherId":1,"categoryId":2}'
      
      # Delete a user by ID
      curl -X DELETE http://localhost:8080/api/users/1

## Future Enhancements

- User authentication and roles

- Advanced AI recommendation algorithms

- Analytics dashboard for admins

- Cloud deployment (AWS, Azure, etc.)

## Contributing

- Fork the repository

- Create a feature branch

- Commit your changes

- Push to your branch and create a Pull Request

## License

- This project is licensed under the MIT License.


## Author

Sachin Maurya

LinkedIn: https://www.linkedin.com/in/sachin-maurya-b11089219/

GitHub: https://github.com/sachinoo511
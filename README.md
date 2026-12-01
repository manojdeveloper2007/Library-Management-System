# Library Management System – Java OOP

A console-based Library Management System developed using Java and Object-Oriented Programming (OOP) principles. This project allows users to manage books and library operations through a simple command-line interface.

The application uses Java's `ArrayList` collection to store and manage book records temporarily in memory without using JDBC or an external database.

## Features

- **Add Books:** Add new books to the library.
- **View Books:** Display all available books.
- **Search Books:** Search for books using their ID or title.
- **Update Books:** Modify existing book details.
- **Delete Books:** Remove books from the library.
- **Issue Books:** Issue books to library members.
- **Return Books:** Return previously issued books.
- **Availability Tracking:** Check whether a book is available or issued.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList (Java Collections Framework)
- Java Scanner (User Input)
- Command-Line Interface (CLI)

## OOP Concepts Implemented

- **Encapsulation:** Protecting book and library data using private fields and public methods.
- **Inheritance:** Reusing common properties and behaviours through inheritance where appropriate.
- **Polymorphism:** Implementing method overriding and runtime polymorphism where appropriate.
- **Abstraction:** Hiding implementation details using abstract classes and interfaces.
- **Composition:** Managing relationships between library components and their associated objects.

## Data Storage

This project uses `ArrayList` for temporary in-memory data storage. All records are maintained during program execution. Data is not permanently stored and will be lost when the application terminates.

## Future Improvements

- Integrate JDBC with MySQL for permanent data storage.
- Implement user authentication for librarians and members.
- Add fine calculation for overdue books.
- Implement exception handling and input validation.
- Develop a graphical user interface or web-based application.

## Learning Objective

The main objective of this project is to strengthen Java programming skills and gain practical experience implementing Object-Oriented Programming concepts through a real-world application.

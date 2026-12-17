# Library Management System

A desktop-based Library Management System developed using **Java
Swing**, **MySQL**, and **JDBC**. The application provides a graphical
interface for managing books and members, and for recording book
borrowing and returns.

## Features

### Book Management

-   Add new books with a title and author.
-   View the books stored in the database.
-   Search for books.
-   Update a book's title or author.
-   Delete a book.

### Member Management

-   Register new library members.
-   View registered members.
-   Delete members, subject to the database's referential-integrity
    rules.

### Borrowing and Returning

-   Borrow a book using its book ID and a member ID.
-   Check whether the book and member exist before borrowing.
-   Prevent borrowing a book that is not available.
-   Record borrowing information in the database.
-   Return a borrowed book using its borrowing record ID.
-   Update the book's availability after a successful return.

## Technology Stack

  Technology     Purpose
  -------------- -----------------------------------
  Java           Main programming language
  Java Swing     Desktop graphical user interface
  MySQL          Relational database
  JDBC           Connection between Java and MySQL
  Maven          Project and dependency management
  NetBeans IDE   Development environment


### Main Classes

  -----------------------------------------------------------------------
  Class                               Responsibility
  ----------------------------------- -----------------------------------
  `LibraryManagementSystem.java`      Application entry point; launches
                                      the GUI.

  `MainFrame.java`                    Builds the Swing interface and
                                      handles user actions.

  `Book.java`                         Represents a book and its
                                      properties.

  `Member.java`                       Represents a library member and
                                      their properties.

  `Library.java`                      Contains library operations,
                                      validation, and database queries.

  `DatabaseConnection.java`           Creates the JDBC connection to
                                      MySQL.
  -----------------------------------------------------------------------

`MainFrame.java` handles both the GUI and its event actions, so the
application follows an MVC-inspired structure rather than a strict MVC
implementation.

## Requirements

Install the following before running the application:

-   Java Development Kit (JDK) compatible with the project's configured
    Java version.
-   Apache Maven.
-   MySQL Server.
-   NetBeans IDE  that supports Maven projects.

## Database Setup

1.  Start the MySQL server.
2.  Create a database for the application. For example:

``` sql
CREATE DATABASE library_management_system;
```

3.  Select the database:

``` sql
USE library_management_system;
```

4.  Create the tables required by the application. The following is a
    reference schema; check that the column names and data types match
    the SQL statements used in `Library.java`.

``` sql
CREATE TABLE books (
    book_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'AVAILABLE'
);

CREATE TABLE members (
    member_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    email VARCHAR(255) NOT NULL
);

CREATE TABLE borrow_records (
    record_id INT AUTO_INCREMENT PRIMARY KEY,
    book_id INT NOT NULL,
    member_id INT NOT NULL,
    borrow_date DATE NOT NULL,
    return_date DATE NULL,
    CONSTRAINT fk_borrow_book
        FOREIGN KEY (book_id) REFERENCES books(book_id),
    CONSTRAINT fk_borrow_member
        FOREIGN KEY (member_id) REFERENCES members(member_id)
);
```


## Configure the Database Connection

Open `DatabaseConnection.java` and configure the JDBC URL, MySQL
username, and password for your local environment.

Example configuration:

``` java
private static final String URL =
        "jdbc:mysql://localhost:3306/library_management_system";
private static final String USER = "mysql_username";
private static final String PASSWORD = "mysql_password";
```

Replace the example username and password with your own MySQL
credentials. Do not upload real database passwords or other secrets to
GitHub. For a public repository, use environment variables or a local
configuration file excluded from version control.

Ensure that the MySQL JDBC driver dependency is included in `pom.xml`.
If it is not already present, add the appropriate MySQL Connector/J
dependency and use a version compatible with your project.

## Build and Run

### Using NetBeans

1.  Open NetBeans.
2.  Select **File → Open Project**.
3.  Choose the project folder containing `pom.xml`.
4.  Allow Maven to load the project dependencies.
5.  Check the database settings in `DatabaseConnection.java`.
6.  Start MySQL and ensure the database and tables have been created.
7.  Locate `LibraryManagementSystem.java`.
8.  Run the project.

### Using the Command Line

From the project directory, run:

``` bash
mvn clean package
```

Then run the application using NetBeans or the generated JAR, if the
Maven project is configured to package an executable JAR with the
required dependencies.

## Using the Application

1.  **Books:** Add, view, search, update, and delete book records.
2.  **Members:** Register and view members, and delete a member when
    database constraints allow it.
3.  **Borrow / Return:** Enter the required IDs to borrow an available
    book. To return a book, enter its borrowing record ID and use the
    Return action.

The application uses the database to persist records, so data remains
available after the application is closed and reopened.

## Validation and Error Handling

The application includes validation for key borrowing operations,
including checking that the supplied book and member IDs are valid and
that the book is available. Borrowing and returning operations use
database transactions so related database changes can be committed
together or rolled back if an operation fails.

Database errors and invalid operations are handled through exception
handling and user-facing messages.

---
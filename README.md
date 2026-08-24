# Engineers Association Management System

A JavaFX desktop application built as a database systems course project . The system supports the internal operations of an Engineers Association , including managing HR employees, registered engineers, projects, and related data, backed by a MySQL database.


## Features

- User login / sign up
- Employee (HR staff) management: add, search, update, delete, and a hierarchical tree view of the reporting structure
- Engineer (association member) management: add, search, update and delete
- Project management: add, search, update, delete , status and year-based summary tables
- Dashboard with a bar chart of income and expenses by year




## Getting Started

1. Create a MySQL database with the required schema.
2. Copy `db.properties.example` to a new file named `db.properties`, and fill in your local database settings:
   ```properties
   db.host=127.0.0.1
   db.port=3306
   db.name=k
   db.user=root
   db.password=YOUR_PASSWORD
   ```
   `db.properties` must sit at the project root (same level as the `src` folder). It's excluded from version control since it holds sensitive credentials.
3. Run `Main.java` as a Java Application.

## Project Structure

- `src/application` — controllers, models, and FXML screens
- `db.properties.example` — template for local database configuration
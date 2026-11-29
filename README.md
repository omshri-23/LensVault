
# LensVault 📷

### Camera & Equipment Rental Management System

LensVault is a Java Swing desktop application designed to manage camera and photography equipment rentals. It provides a simple interface for managing equipment, customers, rental records, and payments using an Oracle database.

## ✨ Features

- Dashboard with equipment and customer statistics
- Equipment management (Add, View, Update, Delete)
- Customer management (Add, View, Update, Delete)
- Equipment search functionality
- Customer search functionality
- Oracle Database connectivity
- User-friendly desktop interface
- Dark-themed UI with gold accents

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Desktop user interface |
| Oracle Database 10g XE | Database management |
| JDBC | Database connectivity |
| Eclipse IDE | Development environment |

## 📁 Project Structure

```text
LensVault/
├── src/
│   └── lensvault/
│       ├── Main.java
│       ├── AppTheme.java
│       ├── DBConnection.java
│       ├── DashboardFrame.java
│       ├── EquipmentDAO.java
│       ├── EquipmentFrame.java
│       ├── CustomerDAO.java
│       └── CustomerFrame.java
├── .gitignore
└── README.md
```

## ⚙️ Requirements

- Java JDK
- Eclipse IDE
- Oracle Database 10g XE
- Oracle JDBC Driver (ojdbc14.jar)

## 🚀 Setup Instructions

1. Clone this repository:

   ```bash
   git clone https://github.com/omshri-23/LensVault.git
   ```

2. Open Eclipse IDE.

3. Import the project as an existing Java project or create a Java project and copy the source files into it.

4. Add the Oracle JDBC driver (`ojdbc14.jar`) to the project's build path.

5. Create an Oracle database user named `lensvault`.

6. Create the required database tables and sequences.

7. Configure the database connection in `DBConnection.java` using your local Oracle XE connection.

8. Set the database password through the `LENSVAULT_DB_PASSWORD` environment variable.

9. Run `Main.java` to launch the application.

## 🗄️ Database Tables

- EQUIPMENT
- CUSTOMER
- RENTAL
- PAYMENT

The application uses Oracle sequences for generating primary key values.

## 👨‍💻 Developer

**Omshri Anil Singh**

GitHub: [@omshri-23](https://github.com/omshri-23)

## 📌 Project Purpose

Developed as an academic mini-project to demonstrate Java Swing GUI development, JDBC connectivity, Oracle database operations, and CRUD functionality.

---

⭐ If you find this project useful, consider giving it a star!

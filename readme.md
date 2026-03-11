# Expense Tracker using Java Swing
A lightweight desktop-based financial management tool designed for simplicity and efficiency.  
This application allows users to record daily expenses, categorize spending, and automatically track total expenditure through a clean graphical user interface.

## Key Features

- **Real-time expense tracking** – Add expenses with category and amount.
- **Dynamic data table** – Uses `JTable` for a structured, spreadsheet-like view of records.
- **Automatic calculations** – Total expenses update instantly when entries are added or deleted.
- **Input validation** – Prevents invalid or empty values from being entered.
- **Selection management** – Users can select and delete specific expense entries.


## Tech Stack & Concepts

| Component | Technology |
|-----------|------------|
| **Language** | Java (JDK 8+) |
| **GUI Framework** | Java Swing / AWT |
| **Data Structure** | `ArrayList` |
| **Programming Concepts** | Object-Oriented Programming, Event-driven Programming |

## System Architecture
The application follows a modular design using Object-Oriented Programming (OOP) principles:

1. **`Expense`**  
   Represents an individual expense with category and amount.

2. **`ExpenseManager`**  
   Handles expense storage and performs calculations such as total spending.

3. **`ExpenseTrackerUI`**  
   Implements the graphical user interface and manages user interactions.

4. **`ExpenseTracker`**  
   Main entry point that launches the application.

### Prerequisites
- Java Development Kit (JDK) installed
- A code editor such as VS Code, IntelliJ IDEA, or Eclipse
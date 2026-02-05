# 🧩 3.2-Patterns1

Software design requires a shift from "just making it work" to creating maintainable and scalable architectures. 
This project focuses on implementing design patterns using a **Ports & Adapters** approach to solve common object-oriented design flaws.

## 📂 Project Structure

The repository is organized into three levels, each exploring a specific pattern and its refactoring process:

### 🚀 Level 1: Singleton Pattern (Undo System)
Ensuring a class has only one instance while providing a global point of access.
* **Core Logic:** Implementation of an `Undo` command manager.
* **Resource Control:** Shared history state across the entire application using a private constructor and `getInstance()`.
* **Methods:**
    * `addCommand(String command)`: Adds a command to the history.
    * `undoCommand()`: Removes and returns the last command.
    * `showHistory()`: Lists all stored commands.

### 🚀 Level 2: Abstract Factory Pattern (International Contacts)
Creating families of related objects (Address/Phone) without specifying their concrete classes.
* **Pattern:** Implementation of a `ContactFactory` for international formatting.
* **Adapters:** `SpainContactFactory` and `USAContactFactory` providing country-specific formats.
* **Components:**
    * **Products:** `Address` and `Phone` interfaces.
    * **Client:** `Contact` class that interacts only with the abstract factory.

### 🚀 Level 3: Strategy Pattern (Report Generator)
Defining a family of algorithms and making them interchangeable at runtime.
* **Core Logic:** A `ReportService` that delegates rendering to a `ReportStrategy`.
* **Interchangeability:** Supports 7 formats (HTML, JSON, XML, PDF, CSV, Excel, Word).
* **OCP Compliance:** Adding new formats as strategies without modifying the service's core logic.

## 📊 Architecture & Design Insights

The project follows **Clean Code** best practices and Hexagonal Architecture:
* **Ports (Interfaces):** Define the "What" (e.g., `ReportStrategy`, `ContactFactory`).
* **Adapters (Implementations):** Define the "How" (e.g., `JsonReport`, `SpainContact`).
* **Refactoring:** Transitioning from rigid logic to flexible composition and dependency inversion.

## 🛠️ Technologies & Tools

* **Language:** Java (JDK 17+).
* **Testing Framework:** JUnit 5.
* **Architecture Style:** Ports & Adapters.
* **Version Control:** Git.

## 📥 Installation

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/FedEx8525/3.1-SOLID_Patterns_Java.git](https://github.com/FedEx8525/3.1-SOLID_Patterns_Java.git)
Explore the Exercises:

Navigate to the src/main/java folder.

Each level (Singleton, Abstract Factory, Strategy) is contained within its own package.

Review the src/test/java folder to see the patterns in action through unit tests.

🤝 Contributions
This is an educational project aimed at mastering Design Patterns. Suggestions for further decoupling or applying additional design patterns (like Decorator or Observer) are welcome.

Developed by Federico Cantore

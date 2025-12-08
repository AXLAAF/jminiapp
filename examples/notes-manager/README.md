# Building a Notes Manager with JMiniApp

In this tutorial, we'll create a fully functional Notes Manager application following the JMiniApp architectural patterns. This example demonstrates state management, JSON serialization, and interactive CLI menus.

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Basic Java knowledge

## Project Structure

Create the following directory structure:

```
examples/notes-manager/
├── pom.xml
├── README.md
└── src/main/java/com/jminiapp/examples/notesmanager/
    ├── Note.java
    ├── NotesManagerState.java
    ├── NotesManagerApp.java
    ├── NotesManagerJSONAdapter.java
    └── NotesManagerAppRunner.java
```

## Key Components

### Note.java
Domain model class that represents a note with fields: `id`, `title`, `content`, `createdAt`, and `updatedAt`. Implements `Serializable` for JSON conversion.

### NotesManagerState.java
Business logic layer (Model) that manages the in-memory collection of notes and provides CRUD operations: `addNote()`, `getAllNotes()`, `findNoteById()`, `updateNote()`, and `deleteNote()`.

### NotesManagerJSONAdapter.java
Persistence layer that handles serialization/deserialization of `NotesManagerState` to/from JSON using Gson. Includes custom serializers for `LocalDateTime` objects.

### NotesManagerApp.java
Presentation layer (View/Controller) that implements the interactive CLI menu system. Displays options and handles user input for all CRUD operations.

### NotesManagerAppRunner.java
Entry point (main class) that instantiates `NotesManagerApp` and starts the application lifecycle.

---

## How to Run

The application can be run on **Linux, macOS, and Windows**. Follow the appropriate instructions for your operating system.

### Prerequisites Check

First, verify that Java and Maven are installed:

```bash
# Check Java version
java -version

# Check Maven version
mvn -version
```

Both should output version information. If not, install Java 11+ and Maven 3.6+ for your OS.

---

### Linux / macOS

#### 1. Navigate to the project directory

```bash
cd examples/notes-manager
```

#### 2. Clean and compile the project

```bash
mvn clean compile
```

Expected output: `BUILD SUCCESS`

#### 3. Run the application

```bash
mvn exec:java -Dexec.mainClass="com.jminiapp.examples.notesmanager.NotesManagerAppRunner"
```

#### Complete One-Line Command

```bash
cd examples/notes-manager && mvn clean compile && mvn exec:java -Dexec.mainClass="com.jminiapp.examples.notesmanager.NotesManagerAppRunner"
```

---

### Windows (Command Prompt)

#### 1. Navigate to the project directory

```cmd
cd examples\notes-manager
```

#### 2. Clean and compile the project

```cmd
mvn clean compile
```

Expected output: `BUILD SUCCESS`

#### 3. Run the application

```cmd
mvn exec:java -Dexec.mainClass="com.jminiapp.examples.notesmanager.NotesManagerAppRunner"
```

#### Complete One-Line Command

```cmd
cd examples\notes-manager && mvn clean compile && mvn exec:java -Dexec.mainClass="com.jminiapp.examples.notesmanager.NotesManagerAppRunner"
```

---

### Windows (PowerShell)

#### 1. Navigate to the project directory

```powershell
cd "examples/notes-manager"
```

#### 2. Clean and compile the project

```powershell
mvn clean compile
```

Expected output: `BUILD SUCCESS`

#### 3. Run the application

```powershell
mvn exec:java -Dexec.mainClass="com.jminiapp.examples.notesmanager.NotesManagerAppRunner"
```

#### Complete Command

```powershell
cd "examples/notes-manager"; mvn clean compile; mvn exec:java -Dexec.mainClass="com.jminiapp.examples.notesmanager.NotesManagerAppRunner"
```

---

## Using the Application

Once the application is running, you will see an interactive menu:

```
╔════════════════════════════════════╗
║   Welcome to Notes Manager 1.0.0   ║
╚════════════════════════════════════╝

┌─ Main Menu ─────────────────────────┐
│ 1. Create a new note                │
│ 2. View all notes                   │
│ 3. View note details                │
│ 4. Update a note                    │
│ 5. Delete a note                    │
│ 6. Delete all notes                 │
│ 7. Exit                             │
└─────────────────────────────────────┘
Choose an option (1-7):
```

Select an option by entering the corresponding number and follow the on-screen prompts.

---

## Troubleshooting

**Problem: "mvn: command not found" or "mvn is not recognized"**
- Maven is not installed or not in your PATH. Install Maven 3.6+ for your operating system.

**Problem: "Java version not supported"**
- Update Java to version 11 or higher: `java -version`

**Problem: "BUILD FAILURE" during compilation**
- Ensure all dependencies are available: `mvn clean install`

---

## Architecture Overview

This application demonstrates JMiniApp framework concepts:

- **Layered Architecture**: Presentation → Business Logic → Persistence
- **Separation of Concerns**: Each class has a single responsibility  
- **CRUD Operations**: Full Create, Read, Update, Delete functionality
- **JSON Serialization**: Persistence with custom type handling
- **Interactive CLI**: User-friendly command-line interface

---

## Author

**AXLAAF** - [https://github.com/AXLAAF](https://github.com/AXLAAF)

For more information about JMiniApp: [https://github.com/luisburgos/jminiapp](https://github.com/luisburgos/jminiapp)

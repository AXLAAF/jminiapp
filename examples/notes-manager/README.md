# Building a Notes Manager with JMiniApp

In this tutorial, we'll create a fully functional Notes Manager application following the JMiniApp architectural patterns. This example demonstrates state management, JSON serialization, and interactive CLI menus.

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Basic Java knowledge

## Step 1: Project Structure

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

## Step 2: Maven Configuration

Create `pom.xml` with dependencies for Gson (JSON processing) and JUnit.
*(Refer to the source code in the repo for the full XML)*

## Step 3: Domain Model (Note.java)

We start by defining our core domain object. The `Note` class represents the data we want to manage.

```java
public class Note implements Serializable {
    private String id;
    private String title;
    private String content;
    // ... constructors and getters
}
```

## Step 4: State Management (NotesManagerState.java)

This class acts as our Model/Service layer. It holds the application state in memory and provides CRUD operations.

```java
public class NotesManagerState {
    private List<Note> notes;

    public Note addNote(String title, String content) {
        // Business logic validation
        if (title.isEmpty()) throw new IllegalArgumentException("Title required");
        Note note = new Note(title, content);
        notes.add(note);
        return note;
    }
    // ... other CRUD methods
}
```

## Step 5: Persistence (NotesManagerJSONAdapter.java)

This adapter handles the serialization of our state to JSON format, respecting the separation of concerns.

```java
public class NotesManagerJSONAdapter {
    private final Gson gson;

    public String toJSON(NotesManagerState state) {
        return gson.toJson(state);
    }
    // ... deserialization logic
}
```

## Step 6: User Interface (NotesManagerApp.java)

This class handles the presentation logic (CLI). It implements the main loop and menu system.

```java
public class NotesManagerApp {
    public void start() {
        System.out.println("Welcome to Notes Manager");
        while (running) {
            displayMenu();
            handleUserChoice();
        }
    }
    // ... menu handling logic
}
```

## How to Run

```bash
cd examples/notes-manager
mvn clean compile
mvn exec:java -Dexec.mainClass="com.jminiapp.examples.notesmanager.NotesManagerAppRunner"
```

---

## Author

AXLAAF - https://github.com/AXLAAF

For more information about JMiniApp, visit the official repository: https://github.com/luisburgos/jminiapp

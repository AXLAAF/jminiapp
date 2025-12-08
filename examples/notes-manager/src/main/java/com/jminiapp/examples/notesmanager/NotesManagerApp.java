package com.jminiapp.examples.notesmanager;

import java.util.Scanner;

/**
 * Notes Manager Application.
 * 
 * Presentation Layer: Handles user interaction through CLI menu.
 * This class implements the View and Controller aspects of MVC.
 * 
 * This application demonstrates how to create a note management system
 * with CRUD operations following the JMiniApp framework patterns.
 * 
 * Features:
 * - Create new notes
 * - View all notes
 * - Update existing notes
 * - Delete notes
 * - Interactive CLI menu
 * 
 * Hot Spot: User interaction and menu handling can be extended with:
 * - Additional commands
 * - File export functionality
 * - Search/filter operations
 */
public class NotesManagerApp {
    private NotesManagerState state;
    private Scanner scanner;
    private boolean running;

    /**
     * Constructor initializes the application with fresh state.
     * 
     * Frozen Spot: Application initialization contract.
     */
    public NotesManagerApp() {
        this.state = new NotesManagerState();
        this.scanner = new Scanner(System.in);
        this.running = true;
    }

    /**
     * Starts the Notes Manager application.
     * 
     * This method implements the main execution loop:
     * 1. Display welcome message
     * 2. Loop: Display menu and handle user choice
     * 3. Shutdown gracefully
     * 
     * Frozen Spot: Application lifecycle structure.
     */
    public void start() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║   Welcome to Notes Manager 1.0.0   ║");
        System.out.println("╚════════════════════════════════════╝\n");

        while (running) {
            displayMenu();
            handleUserChoice();
        }

        shutdown();
    }

    /**
     * Displays the main menu options.
     * Hot Spot: Menu options can be extended with additional commands.
     */
    private void displayMenu() {
        System.out.println("\n┌─ Main Menu ─────────────────────────┐");
        System.out.println("│ 1. Create a new note                │");
        System.out.println("│ 2. View all notes                   │");
        System.out.println("│ 3. View note details                │");
        System.out.println("│ 4. Update a note                    │");
        System.out.println("│ 5. Delete a note                    │");
        System.out.println("│ 6. Delete all notes                 │");
        System.out.println("│ 7. Exit                             │");
        System.out.println("└─────────────────────────────────────┘");
        System.out.print("Choose an option (1-7): ");
    }

    /**
     * Handles user menu selections.
     * Hot Spot: Command processing logic that can be extended.
     */
    private void handleUserChoice() {
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1": createNote(); break;
            case "2": viewAllNotes(); break;
            case "3": viewNoteDetails(); break;
            case "4": updateNote(); break;
            case "5": deleteNote(); break;
            case "6": deleteAllNotes(); break;
            case "7": running = false; break;
            default: System.out.println(" Invalid option. Please choose 1-7.");
        }
    }

    /**
     * Creates a new note by prompting the user for title and content.
     * Hot Spot: Business rule application for note creation.
     */
    private void createNote() {
        System.out.println("\n┌─ Create New Note ─────────────────┐");
        System.out.print("Enter note title: ");
        String title = scanner.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println(" Title cannot be empty.");
            return;
        }

        System.out.print("Enter note content: ");
        String content = scanner.nextLine().trim();

        if (content.isEmpty()) {
            System.out.println(" Content cannot be empty.");
            return;
        }

        try {
            Note newNote = state.addNote(title, content);
            System.out.println(" Note created successfully!");
            System.out.println("   ID: " + newNote.getId());
        } catch (IllegalArgumentException e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }

    /**
     * Displays all notes in the collection.
     */
    private void viewAllNotes() {
        System.out.println("\n┌─ All Notes ──────────────────────┐");
        
        if (state.getNoteCount() == 0) {
            System.out.println("No notes available.");
        } else {
            int index = 1;
            for (Note note : state.getAllNotes()) {
                System.out.printf("%d. [%s] %s\n", index, note.getId().substring(0, 8), note.getTitle());
                index++;
            }
        }
        
        System.out.println("Total notes: " + state.getNoteCount());
    }

    /**
     * Displays detailed information about a specific note.
     */
    private void viewNoteDetails() {
        System.out.println("\n┌─ View Note Details ──────────────┐");
        System.out.print("Enter note ID (or first 8 characters): ");
        String idInput = scanner.nextLine().trim();

        for (Note note : state.getAllNotes()) {
            if (note.getId().startsWith(idInput)) {
                System.out.println("\nID: " + note.getId());
                System.out.println("Title: " + note.getTitle());
                System.out.println("Content:\n" + note.getContent());
                System.out.println("Created: " + note.getCreatedAt());
                System.out.println("Updated: " + note.getUpdatedAt());
                return;
            }
        }

        System.out.println(" Note not found.");
    }

    /**
     * Updates an existing note.
     * Hot Spot: Business rule application for note updates.
     */
    private void updateNote() {
        System.out.println("\n┌─ Update Note ────────────────────┐");
        System.out.print("Enter note ID (or first 8 characters): ");
        String idInput = scanner.nextLine().trim();

        String fullId = null;
        for (Note note : state.getAllNotes()) {
            if (note.getId().startsWith(idInput)) {
                fullId = note.getId();
                break;
            }
        }

        if (fullId == null) {
            System.out.println(" Note not found.");
            return;
        }

        System.out.print("Enter new title: ");
        String newTitle = scanner.nextLine().trim();

        System.out.print("Enter new content: ");
        String newContent = scanner.nextLine().trim();

        if (state.updateNote(fullId, newTitle, newContent)) {
            System.out.println(" Note updated successfully!");
        } else {
            System.out.println(" Failed to update note.");
        }
    }

    /**
     * Deletes a specific note.
     */
    private void deleteNote() {
        System.out.println("\n┌─ Delete Note ────────────────────┐");
        System.out.print("Enter note ID (or first 8 characters): ");
        String idInput = scanner.nextLine().trim();

        String fullId = null;
        for (Note note : state.getAllNotes()) {
            if (note.getId().startsWith(idInput)) {
                fullId = note.getId();
                break;
            }
        }

        if (fullId == null) {
            System.out.println(" Note not found.");
            return;
        }

        System.out.print("Are you sure? (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();

        if ("yes".equals(confirmation) || "y".equals(confirmation)) {
            if (state.deleteNote(fullId)) {
                System.out.println(" Note deleted successfully!");
            } else {
                System.out.println(" Failed to delete note.");
            }
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    /**
     * Deletes all notes after confirmation.
     */
    private void deleteAllNotes() {
        System.out.println("\n┌─ Delete All Notes ──────────────┐");
        System.out.println("  This will delete " + state.getNoteCount() + " note(s).");
        System.out.print("Are you sure? (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();

        if ("yes".equals(confirmation) || "y".equals(confirmation)) {
            state.clearAllNotes();
            System.out.println(" All notes deleted!");
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    /**
     * Gets the current application state.
     * Hot Spot: State access for testing and extension.
     *
     * @return The NotesManagerState object
     */
    public NotesManagerState getState() {
        return state;
    }

    /**
     * Cleanly shuts down the application.
     * 
     * Frozen Spot: Application shutdown protocol.
     * This is where persistence would be triggered in a full framework integration.
     */
    public void shutdown() {
        if (scanner != null) {
            scanner.close();
        }
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║  Thank you for using Notes Manager ║");
        System.out.println("╚════════════════════════════════════╝\n");
    }
}

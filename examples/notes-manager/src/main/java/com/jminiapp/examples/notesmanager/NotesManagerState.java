package com.jminiapp.examples.notesmanager;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Manages the state of the Notes Manager application.
 * Represents the model layer that holds business logic.
 * Handles all note operations: create, read, update, delete.
 */
public class NotesManagerState {
    private List<Note> notes;

    /**
     * Constructor initializes an empty notes list.
     * This represents the initial state of the application.
     */
    public NotesManagerState() {
        this.notes = new ArrayList<>();
    }

    /**
     * Adds a new note to the collection.
     * Business rule: Both title and content must be non-empty.
     *
     * @param title The note title
     * @param content The note content
     * @return The created Note object
     * @throws IllegalArgumentException if title or content is empty
     */
    public Note addNote(String title, String content) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Note title cannot be empty");
        }
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Note content cannot be empty");
        }
        Note note = new Note(title, content);
        notes.add(note);
        return note;
    }

    /**
     * Retrieves all notes.
     * Returns a defensive copy to prevent external modifications.
     *
     * @return A list of all notes
     */
    public List<Note> getAllNotes() {
        return new ArrayList<>(notes);
    }

    /**
     * Finds a note by its ID using streams.
     *
     * @param id The note ID
     * @return An Optional containing the note if found
     */
    public Optional<Note> findNoteById(String id) {
        return notes.stream()
                .filter(note -> note.getId().equals(id))
                .findFirst();
    }

    /**
     * Updates an existing note.
     * Hot Spot: Business rule application point for updating logic.
     *
     * @param id The note ID
     * @param newTitle The new title
     * @param newContent The new content
     * @return true if the note was updated, false if not found
     */
    public boolean updateNote(String id, String newTitle, String newContent) {
        Optional<Note> noteOptional = findNoteById(id);
        if (noteOptional.isPresent()) {
            Note note = noteOptional.get();
            note.setTitle(newTitle);
            note.setContent(newContent);
            return true;
        }
        return false;
    }

    /**
     * Deletes a note by its ID.
     *
     * @param id The note ID
     * @return true if the note was deleted, false if not found
     */
    public boolean deleteNote(String id) {
        return notes.removeIf(note -> note.getId().equals(id));
    }

    /**
     * Returns the total number of notes.
     *
     * @return The count of notes
     */
    public int getNoteCount() {
        return notes.size();
    }

    /**
     * Clears all notes from the collection.
     * Hot Spot: Used during application reset.
     */
    public void clearAllNotes() {
        notes.clear();
    }

    /**
     * Sets the notes list.
     * Hot Spot: Used during deserialization to restore state from file.
     * This is critical for the import/persistence cycle.
     *
     * @param notes The notes list to set
     */
    public void setNotes(List<Note> notes) {
        this.notes = notes != null ? notes : new ArrayList<>();
    }

    @Override
    public String toString() {
        return "NotesManagerState{" +
                "notes count=" + notes.size() +
                ", notes=" + notes +
                '}';
    }
}

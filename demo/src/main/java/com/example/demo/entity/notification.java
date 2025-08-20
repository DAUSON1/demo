package com.example.demo.entity;

@Entity
public class notification {

    public static final String IDENTITY = null;

    @Id
    
    private Long id;

    private String title;       // Kichwa cha notification
    private String message;     // Ujumbe
    private String date;        // Tarehe (simple string, unaweza tumia LocalDateTime pia)

    // Constructors
    public notification() {}

    public notification(String title, String message, String date) {
        this.title = title;
        this.message = message;
        this.date = date;
    }

    // Getters & Setters
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }

    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }

    public void setMessage(String message) { this.message = message; }

    public String getDate() { return date; }

    public void setDate(String date) { this.date = date; }
}

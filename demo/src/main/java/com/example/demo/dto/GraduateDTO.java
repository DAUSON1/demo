package com.example.demo.dto;

public class GraduateDTO {
    private Long id;
    private String name;
    private String email;
    private int graduationYear;

    // Constructor
    public GraduateDTO() {}

    public GraduateDTO(Long id, String name, String email, int graduationYear) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.graduationYear = graduationYear;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getGraduationYear() { return graduationYear; }
    public void setGraduationYear(int graduationYear) { this.graduationYear = graduationYear; }
}

package com.example.demo.entity;

@Entity
public class Graduate {

    @Id
    @GeneratedValue(strategy = "identity", value = "")
    private Long id;

    private String name;
    private String email;
    private String graduationYear;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getGraduationYear() { return graduationYear; }
    public void setGraduationYear(String graduationYear) { this.graduationYear = graduationYear; }
}

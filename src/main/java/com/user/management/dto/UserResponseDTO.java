package com.user.management.dto;

public class UserResponseDTO {
    private String id;
    private String username;
    private String email;
    private String role;

    public UserResponseDTO(String id, String username, String email, String role) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
    }

    // Getters
    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
}
// AuthResponse.java
package com.ecommerce.dto;

public class AuthResponse {
    private Long userId;
    private String name;
    private String message;

    // Constructors
    public AuthResponse() {}

    public AuthResponse(Long userId, String name, String message) {
        this.userId = userId;
        this.name = name;
        this.message = message;
    }

    // Getters and Setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
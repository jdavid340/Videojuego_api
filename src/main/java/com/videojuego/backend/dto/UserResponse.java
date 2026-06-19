package com.videojuego.backend.dto;

public class UserResponse {

    private String name;
    private String lastname;
    private String email;
    private String phone;
    private String username;

    public UserResponse(String email, String lastname, String name, String phone, String username) {
        this.email = email;
        this.lastname = lastname;
        this.name = name;
        this.phone = phone;
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}

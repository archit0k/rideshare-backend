package com.archit.rideshare.dto;

public class AuthRes {

    private String token;
    private String role;

    public AuthRes(String token, String role) {
        this.token = token;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public String getRole() {
        return role;
    }
}

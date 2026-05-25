package com.example.ek;

public class User {
    private String fullName;
    private String role;

    public User(String fullName, String role){
        this.fullName = fullName;
        this.role = role;
    }

    public String getRole(){
        return role;
    }

    public String getFullName(){
        return fullName;
    }
}

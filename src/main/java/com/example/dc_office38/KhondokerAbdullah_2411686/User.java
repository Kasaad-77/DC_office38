package com.example.dc_office38.KhondokerAbdullah_2411686;
import java.io.Serializable;

public abstract class User implements Serializable {
    protected int userId;
    protected String name;
    protected String role;
    protected String password;
    protected boolean isLoggedIn;

    public User() {
        this.userId = 0;
        this.name = "";
        this.role = "";
        this.password = "";
        this.isLoggedIn = false;
    }

    public User(int userId, String name, String role, String password) {
        this.userId = userId;
        this.name = name;
        this.role = role;
        this.password = password;
        this.isLoggedIn = false;
    }

    public boolean login(int enteredId, String enteredPassword) {
        if (this.userId == enteredId && this.password.equals(enteredPassword)) {
            this.isLoggedIn = true;
            return true;
        }
        return false;
    }

    public void logout() {
        this.isLoggedIn = false;
    }

    public abstract String getDashboardFxmlPath();

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public void setLoggedIn(boolean loggedIn) {
        isLoggedIn = loggedIn;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", role='" + role + '\'' +
                "}";
    }
}

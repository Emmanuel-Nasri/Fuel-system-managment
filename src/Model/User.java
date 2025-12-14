package Model;

import Model.Enum.UserRole;

/**
 * Represents a system user.
 * Demonstrates encapsulation and use of enums.
 */
public class User {
    private final String id;
    private String username;
    private UserRole role;

    public User(String id, String username, UserRole role) {
        this.id = id;
        this.username = username;
        this.role = role;
    }

    // ====== GETTERS ======
    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public UserRole getRole() {
        return role;
    }

    // ====== SETTERS (optional) ======
    public void setUsername(String username) {
        this.username = username;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}

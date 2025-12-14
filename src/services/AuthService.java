package services;

import Model.User;
import Model.Enum.UserRole;
import repositories.UserRepository;
import util.IdGenerator;

import java.util.Optional;

/**
 * Authentication service using the new IdGenerator.
 * Manages login/logout and user creation.
 */
public class AuthService {
    private final UserRepository userRepo;
    private User loggedInUser;

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
        this.loggedInUser = null;
        // create a default admin if none present
        if (userRepo.getAllUsers().isEmpty()) {
            User admin = new User(IdGenerator.generateUserId(), "admin", UserRole.ADMIN);
            userRepo.addUser(admin);
        }
    }

    /**
     * Attempt login by username and role.
     * If username exists and role matches, logs in.
     * If username doesn't exist, creates a new user with the requested role.
     */
    public boolean login(String username, UserRole role) {
        Optional<User> opt = userRepo.getAllUsers().stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst();

        if (opt.isPresent()) {
            User u = opt.get();
            if (u.getRole() != role) {
                return false; // role mismatch
            }
            this.loggedInUser = u;
            return true;
        } else {
            // create a new user using the updated IdGenerator
            User u = new User(IdGenerator.generateUserId(), username, role);
            userRepo.addUser(u);
            this.loggedInUser = u;
            return true;
        }
    }

    public void logout() {
        this.loggedInUser = null;
    }

    public User getLoggedInUser() {
        return loggedInUser;
    }

    public boolean isAdmin() {
        return loggedInUser != null && loggedInUser.getRole() == UserRole.ADMIN;
    }
}

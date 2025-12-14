package repositories;

import Model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repository for managing User objects in-memory.
 */
public class UserRepository {

    private final List<User> users = new ArrayList<>();

    /**
     * Adds a new user to the repository.
     */
    public void addUser(User user) {
        users.add(user);
    }

    /**
     * Finds a user by ID.
     */
    public Optional<User> getUserById(String id) {
        return users.stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    /**
     * Returns all users.
     */
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    /**
     * Removes a user.
     */
    public void removeUser(User user) {
        users.remove(user);
    }
}

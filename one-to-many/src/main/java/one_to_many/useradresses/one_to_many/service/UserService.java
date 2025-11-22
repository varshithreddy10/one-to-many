package one_to_many.useradresses.one_to_many.service;

import one_to_many.useradresses.one_to_many.Entity.User;
import one_to_many.useradresses.one_to_many.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Create user (with or without addresses)
    public User createUser(User user) {
        user.getAdresses().forEach(addr -> addr.setUser(user)); // set relation
        return userRepository.save(user);
    }

    // Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get user by ID
    public User getUserById(Long id) {
        User user =userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        System.out.println(user);
        return user;
    }

    // Update user details
    public User updateUser(Long id, User updatedUser) {
        User existing = getUserById(id);
        existing.setUserName(updatedUser.getUserName());
        existing.setEmail(updatedUser.getEmail());
        return userRepository.save(existing);
    }


    // Delete user (cascade deletes addresses)
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}


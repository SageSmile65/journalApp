package net.engineeringdigest.journalApp.services;

import net.engineeringdigest.journalApp.Entity.JournalEntry;
import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.repos.JournalEntryRepository;
import net.engineeringdigest.journalApp.repos.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void saveUser(User user) {
        userRepository.save(user);
    }

    public User getUserByName(String username) {
        return userRepository.findByUsername(username);
    }

    public User getUserById(ObjectId userId) {
        return userRepository.findById(userId).orElse(null);
    }

    public ArrayList<User> getAll() {
        return new ArrayList<>(userRepository.findAll());
    }

    public void deleteUseById(ObjectId userId) {
        userRepository.deleteById(userId);
    }

    public User updateUser(User user) {
        String username = user.getUsername();
        User oldUser = userRepository.findByUsername(username);
        if(oldUser != null) {
            oldUser.setPassword(user.getPassword());
            userRepository.save(oldUser);
            return oldUser;
        }
        return null;
    }
}

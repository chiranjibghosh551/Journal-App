package com.example.journalApp.service;

import com.example.journalApp.Repository.JournalEntryRepo;
import com.example.journalApp.Repository.UserRepo;
import com.example.journalApp.entity.JournalEntry;
import com.example.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component

public class UserService {

    @Autowired
    private UserRepo userRepo;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public void saveEntry(User user){

        userRepo.save(user);
    }
    public boolean saveUser(User user)
    {
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("USER"));
            userRepo.save(user);
            return true;
        }
        catch (Exception e)
        {
            return false;
        }
    }
    public void saveAdmin(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER", "ADMIN"));
        userRepo.save(user);
    }
    public List<User> getAll()
    {
        return userRepo.findAll();
    }

    public Optional<User> findById(ObjectId id)
    {

        return userRepo.findById(id);
    }
    public void deleteById(ObjectId id)
    {

        userRepo.deleteById(id);
    }
    public User findByUserName(String userName)
    {
        return userRepo.findByUsername(userName);
    }
}

package edu.manipal.cse.lor.service.impl;

import edu.manipal.cse.lor.entity.User;
import edu.manipal.cse.lor.repository.UserRepository;
import edu.manipal.cse.lor.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public User authenticate(String userId, String password) {
        return userRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
    }
}

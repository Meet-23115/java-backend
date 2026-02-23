package com.meet.backend.login;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.meet.backend.user.UserRepository;
import com.meet.backend.user.User;

@RestController
@RequestMapping("/login")
public class loginController {
    private final UserRepository userRepository;

    public loginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping
    public String loginUser(@RequestBody User user) {
        User existingUser = userRepository.findByUsername(user.getName());
        if (existingUser != null && existingUser.getPassword().equals(user.getPassword())) {
            return "Login successful";
        } else {
            return "Invalid username or password";
        }
    }


}

package com.meet.backend.login;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.meet.backend.user.User;
import com.meet.backend.user.UserRepository;

@RestController
@RequestMapping("/login")
@CrossOrigin(origins = "http://localhost:8081")
public class loginController {
    private final UserRepository userRepository;

    public loginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping
    public String loginUser(@RequestBody User user) {
        System.out.println(user.getName());
        User existingUser = userRepository.findByName(user.getName());
        if (existingUser != null && existingUser.getPassword().equals(user.getPassword())) {
            return "200";
        } else {
            return "400";
        }
    }
}

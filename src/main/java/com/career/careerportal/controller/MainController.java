package com.career.careerportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.career.careerportal.entity.User;
import com.career.careerportal.repository.UserRepository;

@Controller
public class MainController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ LOGIN PAGE
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // ✅ REGISTER PAGE
    @GetMapping("/register")
    public String register() {
        return "register";
    }

    // ✅ REGISTER LOGIC
    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {

        user.setRole("ROLE_CANDIDATE"); // default

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        return "redirect:/login";
    }
}
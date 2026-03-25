package com.career.careerportal.controller;

import com.career.careerportal.entity.User;
import com.career.careerportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class RedirectController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/redirect")
    public String redirectAfterLogin(Principal principal) {

        String username = principal.getName();

        User user = userRepository.findByUsername(username);

        if (user.getRole().equals("ROLE_COMPANY")) {
            return "redirect:/company/dashboard";
        } else {
            return "redirect:/candidate/dashboard";
        }
    }
}
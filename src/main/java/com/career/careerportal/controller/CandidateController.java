package com.career.careerportal.controller;

import com.career.careerportal.entity.User;
import com.career.careerportal.repository.JobRepository;
import com.career.careerportal.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;

@Controller
@RequestMapping("/candidate")
public class CandidateController {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        try {
            model.addAttribute("jobs", jobRepository.findAll());
        } catch (Exception e) {
            model.addAttribute("jobs", new ArrayList<>());
        }

        // ✅ USER ADD केला
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = null;
        if (auth!= null)  {
           username = auth.getName();
        }

        User user = userRepository.findByUsername(username);

        if (user == null)  {
            throw new RuntimeException("User not found in database");
        }
        model.addAttribute("user", user);

        return "candidate-dashboard";
    }
}
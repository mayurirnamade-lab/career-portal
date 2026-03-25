package com.career.careerportal.controller;

import com.career.careerportal.entity.User;
import com.career.careerportal.entity.Job;
import com.career.careerportal.entity.Company;
import com.career.careerportal.repository.JobRepository;
import com.career.careerportal.repository.ApplicationRepository;
import com.career.careerportal.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/company")
public class CompanyController {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    // Company Dashboard
    @GetMapping("/dashboard")
    public String companyDashboard(Model model, Principal principal) {

        String username = principal.getName();
        User user = userRepository.findByUsername(username);

        List<Job> jobs = jobRepository.findByUser(user);
        model.addAttribute("jobs", jobs);

        return "company-dashboard";
    }

    // Show Add Job Page
    @GetMapping("/add-job")
    public String showAddJobForm(Model model) {
        model.addAttribute("job", new Job());
        return "add-job";
    }

    // My Jobs
    @GetMapping("/my-jobs")
    public String getMyJobs(Model model, Principal principal) {

        User user = userRepository.findByUsername(principal.getName());
        List<Job> jobs = jobRepository.findByUser(user);

        model.addAttribute("jobs", jobs);

        return "my-jobs";
    }

    // View Applicants
    @GetMapping("/applicants/{jobId}")
    public String viewApplicants(@PathVariable Long jobId, Model model) {

        model.addAttribute("applications", applicationRepository.findAll());

        return "applicants";
    }

    // Delete Job
    @GetMapping("/delete-job/{id}")
    public String deleteJob(@PathVariable Long id) {

        jobRepository.deleteById(id);

        return "redirect:/company/dashboard";
    }

    // Add Job
    @PostMapping("/add-job")
    public String addJob(@ModelAttribute Job job, Principal principal) {

        User user = userRepository.findByUsername(principal.getName());

        job.setUser(user); // IMPORTANT

        jobRepository.save(job);

        return "redirect:/my-jobs";
    }
}
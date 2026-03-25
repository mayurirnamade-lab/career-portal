package com.career.careerportal.repository;

import com.career.careerportal.entity.Job;
import com.career.careerportal.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByUser(User user);
}

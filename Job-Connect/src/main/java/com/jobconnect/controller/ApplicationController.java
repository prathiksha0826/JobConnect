package com.jobconnect.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jobconnect.entity.JobApplication;
import com.jobconnect.service.ApplicationService;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    // Apply for a job
    @PostMapping
    public JobApplication applyForJob(
            @RequestBody JobApplication application) {

        return applicationService.applyForJob(application);
    }

    // Get all applications for a particular job
    @GetMapping("/job/{jobId}")
    public List<JobApplication> getApplicationsByJob(
            @PathVariable Long jobId) {

        return applicationService.getApplicationsByJob(jobId);
    }

    // Get all applications submitted by a user
    @GetMapping("/user/{userId}")
    public List<JobApplication> getApplicationsByUser(
            @PathVariable Long userId) {

        return applicationService.getApplicationsByUser(userId);
    }

    // Get application by ID
    @GetMapping("/{id}")
    public JobApplication getApplicationById(
            @PathVariable Long id) {

        return applicationService.getApplicationById(id);
    }

    // Update application status
    @PutMapping("/{id}/status")
    public JobApplication updateApplicationStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return applicationService.updateApplicationStatus(
                id, status);
    }
}
package com.jobconnect.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jobconnect.entity.Job;
import com.jobconnect.service.JobService;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    // Create a new job
    @PostMapping
    public Job createJob(@RequestBody Job job) {

        return jobService.createJob(job);
    }

    // Get all jobs
    @GetMapping
    public List<Job> getAllJobs() {

        return jobService.getAllJobs();
    }

    // Search jobs by title
    @GetMapping("/search")
    public List<Job> searchJobs(@RequestParam String title) {

        return jobService.searchJobs(title);
    }

    // Get jobs by location
    @GetMapping("/location")
    public List<Job> getJobsByLocation(
            @RequestParam String location) {

        return jobService.getJobsByLocation(location);
    }

    // Get jobs by job type
    @GetMapping("/type")
    public List<Job> getJobsByJobType(
            @RequestParam String jobType) {

        return jobService.getJobsByJobType(jobType);
    }

    // Get jobs posted by a recruiter
    @GetMapping("/recruiter/{recruiterId}")
    public List<Job> getJobsByRecruiter(
            @PathVariable Long recruiterId) {

        return jobService.getJobsByRecruiter(recruiterId);
    }

    // Update job by recruiter
    @PutMapping("/{id}/recruiter/{recruiterId}")
    public Job updateJobByRecruiter(
            @PathVariable Long id,
            @PathVariable Long recruiterId,
            @RequestBody Job job) {

        return jobService.updateJobByRecruiter(
                id,
                recruiterId,
                job
        );
    }

    // Delete job by recruiter
    @DeleteMapping("/{id}/recruiter/{recruiterId}")
    public String deleteJobByRecruiter(
            @PathVariable Long id,
            @PathVariable Long recruiterId) {

        jobService.deleteJobByRecruiter(
                id,
                recruiterId
        );

        return "Job deleted successfully";
    }

    // Get job by ID
    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id) {

        return jobService.getJobById(id);
    }

    // Update job
    @PutMapping("/{id}")
    public Job updateJob(
            @PathVariable Long id,
            @RequestBody Job job) {

        return jobService.updateJob(id, job);
    }

    // Delete job
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {

        jobService.deleteJob(id);

        return "Job deleted successfully";
    }
}
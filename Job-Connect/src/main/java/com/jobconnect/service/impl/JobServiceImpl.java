package com.jobconnect.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobconnect.entity.Job;
import com.jobconnect.repository.JobRepository;
import com.jobconnect.service.JobService;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    // Create a new job
    @Override
    public Job createJob(Job job) {

        return jobRepository.save(job);
    }

    // Get all jobs
    @Override
    public List<Job> getAllJobs() {

        return jobRepository.findAll();
    }

    // Get job by ID
    @Override
    public Job getJobById(Long id) {

        return jobRepository.findById(id).orElse(null);
    }

    // Search jobs by title
    @Override
    public List<Job> searchJobs(String title) {

        return jobRepository.findByTitleContainingIgnoreCase(title);
    }

    // Get jobs by location
    @Override
    public List<Job> getJobsByLocation(String location) {

        return jobRepository.findByLocationIgnoreCase(location);
    }

    // Get jobs by job type
    @Override
    public List<Job> getJobsByJobType(String jobType) {

        return jobRepository.findByJobTypeIgnoreCase(jobType);
    }

    // Update job
    @Override
    public Job updateJob(Long id, Job job) {

        Job existingJob =
                jobRepository.findById(id).orElse(null);

        if (existingJob != null) {

            existingJob.setTitle(job.getTitle());
            existingJob.setCompany(job.getCompany());
            existingJob.setLocation(job.getLocation());
            existingJob.setJobType(job.getJobType());
            existingJob.setExperience(job.getExperience());
            existingJob.setSalary(job.getSalary());
            existingJob.setDescription(job.getDescription());

            return jobRepository.save(existingJob);
        }

        return null;
    }

    // Delete job
    @Override
    public void deleteJob(Long id) {

        jobRepository.deleteById(id);
    }

    // Update job by recruiter
    @Override
    public Job updateJobByRecruiter(
            Long id,
            Long recruiterId,
            Job job) {

        Job existingJob =
                jobRepository.findByIdAndRecruiterId(
                        id,
                        recruiterId
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Job not found or you are not authorized to update this job"
                        )
                );

        existingJob.setTitle(job.getTitle());
        existingJob.setCompany(job.getCompany());
        existingJob.setLocation(job.getLocation());
        existingJob.setJobType(job.getJobType());
        existingJob.setExperience(job.getExperience());
        existingJob.setSalary(job.getSalary());
        existingJob.setDescription(job.getDescription());

        return jobRepository.save(existingJob);
    }

    // Delete job by recruiter
    @Override
    public void deleteJobByRecruiter(
            Long id,
            Long recruiterId) {

        Job existingJob =
                jobRepository.findByIdAndRecruiterId(
                        id,
                        recruiterId
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Job not found or you are not authorized to delete this job"
                        )
                );

        jobRepository.delete(existingJob);
    }

    // Get all jobs posted by a recruiter
    @Override
    public List<Job> getJobsByRecruiter(
            Long recruiterId) {

        return jobRepository.findAll()
                .stream()
                .filter(job ->
                        recruiterId.equals(
                                job.getRecruiterId()
                        )
                )
                .toList();
    }
}
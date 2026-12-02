package com.jobconnect.service;

import java.util.List;

import com.jobconnect.entity.Job;

public interface JobService {

    Job createJob(Job job);

    List<Job> getAllJobs();

    Job getJobById(Long id);

    Job updateJob(Long id, Job job);

    void deleteJob(Long id);

    List<Job> searchJobs(String title);

    List<Job> getJobsByLocation(String location);

    List<Job> getJobsByJobType(String jobType);

    Job updateJobByRecruiter(Long id, Long recruiterId, Job job);

    void deleteJobByRecruiter(Long id, Long recruiterId);

    List<Job> getJobsByRecruiter(Long recruiterId);
}
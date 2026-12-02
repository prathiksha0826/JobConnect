package com.jobconnect.service;

import java.util.List;

import com.jobconnect.entity.JobApplication;

public interface ApplicationService {

    JobApplication applyForJob(JobApplication application);

    List<JobApplication> getApplicationsByJob(Long jobId);

    List<JobApplication> getApplicationsByUser(Long userId);

    JobApplication getApplicationById(Long id);

    JobApplication updateApplicationStatus(Long id, String status);
}
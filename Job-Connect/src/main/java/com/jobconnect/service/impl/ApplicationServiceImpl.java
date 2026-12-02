package com.jobconnect.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobconnect.entity.JobApplication;
import com.jobconnect.exception.DuplicateApplicationException;
import com.jobconnect.repository.ApplicationRepository;
import com.jobconnect.service.ApplicationService;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Override
    public JobApplication applyForJob(JobApplication application) {

        // Check whether the user has already applied for this job
        boolean alreadyApplied =
                applicationRepository.existsByJobIdAndUserId(
                        application.getJobId(),
                        application.getUserId()
                );

        if (alreadyApplied) {

            throw new DuplicateApplicationException(
                    "You have already applied for this job"
            );
        }

        // Set default application status
        application.setStatus("APPLIED");

        return applicationRepository.save(application);
    }

    @Override
    public List<JobApplication> getApplicationsByJob(Long jobId) {

        return applicationRepository.findByJobId(jobId);
    }

    @Override
    public List<JobApplication> getApplicationsByUser(Long userId) {

        return applicationRepository.findByUserId(userId);
    }

    @Override
    public JobApplication getApplicationById(Long id) {

        return applicationRepository.findById(id)
                .orElse(null);
    }

    @Override
    public JobApplication updateApplicationStatus(
            Long id, String status) {

        JobApplication application =
                applicationRepository.findById(id)
                .orElse(null);

        if (application != null) {

            application.setStatus(status);

            return applicationRepository.save(application);
        }

        return null;
    }
}
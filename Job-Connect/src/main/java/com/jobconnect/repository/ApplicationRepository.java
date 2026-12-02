package com.jobconnect.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobconnect.entity.JobApplication;

public interface ApplicationRepository extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByJobId(Long jobId);

    List<JobApplication> findByUserId(Long userId);

    boolean existsByJobIdAndUserId(Long jobId, Long userId);
}
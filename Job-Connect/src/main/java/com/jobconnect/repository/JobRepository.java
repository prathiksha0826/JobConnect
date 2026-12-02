package com.jobconnect.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobconnect.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByTitleContainingIgnoreCase(String title);

    List<Job> findByLocationIgnoreCase(String location);

    List<Job> findByJobTypeIgnoreCase(String jobType);

    Optional<Job> findByIdAndRecruiterId(Long id, Long recruiterId);

    boolean existsByIdAndRecruiterId(Long id, Long recruiterId);
}
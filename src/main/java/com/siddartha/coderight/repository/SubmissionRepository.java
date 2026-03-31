package com.siddartha.coderight.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.siddartha.coderight.model.Submission;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {
}
package com.siddartha.coderight.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.siddartha.coderight.model.Problem;

public interface ProblemRepository extends JpaRepository<Problem, Long> {
}
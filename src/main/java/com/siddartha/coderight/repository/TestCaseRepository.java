package com.siddartha.coderight.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.siddartha.coderight.model.TestCase;

import java.util.List;

public interface TestCaseRepository extends JpaRepository<TestCase, Long> {

    List<TestCase> findByProblemId(Long problemId);

}
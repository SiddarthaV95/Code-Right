package com.siddartha.coderight.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.time.LocalDateTime;

import com.siddartha.coderight.model.Submission;
import com.siddartha.coderight.repository.SubmissionRepository;

@Service
@RequiredArgsConstructor
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final JudgeService judgeService;

    public Submission createSubmission(Submission submission){

        submission.setStatus("Pending");
        submission.setCreatedAt(LocalDateTime.now());

        Submission saved = submissionRepository.save(submission);

        judgeService.judgeSubmission(saved);

        return saved;
    }
}
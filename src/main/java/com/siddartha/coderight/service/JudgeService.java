package com.siddartha.coderight.service;

import java.util.List;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.siddartha.coderight.model.Submission;
import com.siddartha.coderight.model.TestCase;
import com.siddartha.coderight.repository.SubmissionRepository;
import com.siddartha.coderight.repository.TestCaseRepository;

@Service
@RequiredArgsConstructor
public class JudgeService {

    private final SubmissionRepository submissionRepository;
    private final CodeRunner codeRunner; 
    private final TestCaseRepository testCaseRepository;

    public void judgeSubmission(Submission submission){

    try {

        List<TestCase> testCases =
        testCaseRepository.findByProblemId(submission.getProblem().getId());

        for(TestCase testCase : testCases){

            String output = codeRunner.runCppCode(
                    submission.getCode(),
                    testCase.getInputData()
            );

            String expected = testCase.getExpectedOutput().trim();

            if(!output.trim().equals(expected)){

                submission.setStatus("Wrong Answer");
                submissionRepository.save(submission);
                return;
            }
        }

        submission.setStatus("Accepted");
        submission.setExecutionTime(25L);
        submission.setMemoryUsed(10L);

    } catch(Exception e){

    if(e.getMessage().contains("Time Limit Exceeded")){
        submission.setStatus("Time Limit Exceeded");
    } else {
        submission.setStatus("Runtime Error");
    }
}

    submissionRepository.save(submission);
}
}
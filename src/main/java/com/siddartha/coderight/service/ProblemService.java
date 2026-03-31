package com.siddartha.coderight.service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.siddartha.coderight.model.Problem;
import com.siddartha.coderight.repository.ProblemRepository;

@Service
@RequiredArgsConstructor
public class ProblemService {

    private final ProblemRepository problemRepository;

    public List<Problem> getAllProblems() {
        return problemRepository.findAll();
    }

    public Problem createProblem(Problem problem) {

    if(problem.getTestCases() != null){
        problem.getTestCases().forEach(tc -> tc.setProblem(problem));
    }

    return problemRepository.save(problem);
}
}
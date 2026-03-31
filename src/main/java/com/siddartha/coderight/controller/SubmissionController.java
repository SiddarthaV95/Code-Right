package com.siddartha.coderight.controller;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

import com.siddartha.coderight.model.Submission;
import com.siddartha.coderight.service.SubmissionService;

@RestController
@RequestMapping("/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping
    public Submission submitCode(@RequestBody Submission submission){
        return submissionService.createSubmission(submission);
    }
}
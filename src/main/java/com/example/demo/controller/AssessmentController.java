package com.example.demo.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.AssessmentAttempt;
import com.example.demo.repository.AssessmentAttemptRepository;

@RestController
@RequestMapping("/assessment")
@CrossOrigin("*")
public class AssessmentController {

    @Autowired
    private AssessmentAttemptRepository attemptRepo;

    // START EXAM
    @PostMapping("/start")
    public AssessmentAttempt startAssessment() {

        AssessmentAttempt attempt =
                new AssessmentAttempt();

        attempt.setStartTime(LocalDateTime.now());
        attempt.setStatus("STARTED");

        return attemptRepo.save(attempt);
    }

    // SUBMIT EXAM
    @PutMapping("/submit/{id}")
    public AssessmentAttempt submitAssessment(
            @PathVariable Long id) {

        AssessmentAttempt attempt =
                attemptRepo.findById(id).orElse(null);

        if (attempt != null) {

            attempt.setEndTime(LocalDateTime.now());
            attempt.setStatus("SUBMITTED");

            return attemptRepo.save(attempt);
        }

        return null;
    }

    // GET ALL ATTEMPTS
    @GetMapping
    public List<AssessmentAttempt> getAllAttempts() {

        return attemptRepo.findAll();
    }
}
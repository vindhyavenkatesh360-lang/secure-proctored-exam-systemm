package com.example.demo.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.ViolationLog;
import com.example.demo.repository.ViolationLogRepository;

@RestController
@RequestMapping("/violations")
@CrossOrigin(origins = "http://localhost:3000")
public class ViolationController {

    @Autowired
    private ViolationLogRepository violationRepo;

    @PostMapping
    public ViolationLog saveViolation(
            @RequestBody ViolationLog violation) {

        violation.setTimestamp(LocalDateTime.now());

        return violationRepo.save(violation);
    }

    @GetMapping
    public List<ViolationLog> getAllViolations() {

        return violationRepo.findAll();
    }
}
package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.AssessmentAttempt;

public interface AssessmentAttemptRepository
       extends JpaRepository<AssessmentAttempt, Long> {

}
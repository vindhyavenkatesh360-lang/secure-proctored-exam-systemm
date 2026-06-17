package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.ViolationLog;

public interface ViolationLogRepository
       extends JpaRepository<ViolationLog, Long> {

}
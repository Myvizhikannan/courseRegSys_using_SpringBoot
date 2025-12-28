package com.example.courseRegistrationSystem.repository;

import com.example.courseRegistrationSystem.model.student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface studentRepo extends JpaRepository<student,Integer> {
}

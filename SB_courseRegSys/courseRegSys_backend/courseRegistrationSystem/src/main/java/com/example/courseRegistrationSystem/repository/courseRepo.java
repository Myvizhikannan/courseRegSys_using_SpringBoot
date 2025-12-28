package com.example.courseRegistrationSystem.repository;

import com.example.courseRegistrationSystem.model.course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface courseRepo extends JpaRepository<course, Integer> {


}

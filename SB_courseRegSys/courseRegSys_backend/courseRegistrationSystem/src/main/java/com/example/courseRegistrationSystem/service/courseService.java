package com.example.courseRegistrationSystem.service;

import com.example.courseRegistrationSystem.model.course;
import com.example.courseRegistrationSystem.model.student;
import com.example.courseRegistrationSystem.repository.courseRepo;
import com.example.courseRegistrationSystem.repository.studentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class courseService {


    @Autowired
    courseRepo courseRepo;

    @Autowired
    studentRepo studentRepo;

    public List<course> getAvailableCourse() {
        return courseRepo.findAll();
    }
    public List<student> getEnrolledStudent(){
        return studentRepo.findAll();
    }

    public void RegisterCourse(String name, String mailId, String courseName) {
        studentRepo.save(new student(name,mailId,courseName));
    }
}

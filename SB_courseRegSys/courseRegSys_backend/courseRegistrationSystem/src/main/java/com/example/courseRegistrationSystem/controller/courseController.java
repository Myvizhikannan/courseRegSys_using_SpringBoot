package com.example.courseRegistrationSystem.controller;

import com.example.courseRegistrationSystem.model.course;
import com.example.courseRegistrationSystem.model.student;
import com.example.courseRegistrationSystem.service.courseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@CrossOrigin(origins="http://localhost:5501")
public class courseController {
    @Autowired
    courseService service;

    @GetMapping("/courses")
    public List<course> getAvailableCourse(){
        return service.getAvailableCourse();
    }

    @GetMapping("course/enrolled")
    public List<student> getEnrolledStudent(){
        return service.getEnrolledStudent();
    }

    @PostMapping("course/Register")
    public String RegisterCourse(@RequestParam("student_name") String name,
                                 @RequestParam("email") String mailId,
                                 @RequestParam("course_name") String course_name){
        service.RegisterCourse(name,mailId,course_name);
        return "congratulation "+ name +"!you are successfully registered "+course_name+" course";
    }
}

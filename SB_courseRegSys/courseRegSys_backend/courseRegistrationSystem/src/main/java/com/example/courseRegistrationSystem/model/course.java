package com.example.courseRegistrationSystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class course {
    @Id
    private int course_id;
    private String CourseName;
    private String Trainer;
    private int durationInWeek;

}

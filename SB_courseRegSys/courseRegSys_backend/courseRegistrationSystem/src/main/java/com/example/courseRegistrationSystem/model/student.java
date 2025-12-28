package com.example.courseRegistrationSystem.model;
import jakarta.validation.constraints.Email;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
public class student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int student_id;
    private String student_name;
    @Email(message="invalid mailId")
    @NotBlank(message = "mailId is required")
    private String email;
    private String course_name;

    public student(String student_name, String email, String course_name) {
        this.student_name = student_name;
        this.email = email;
        this.course_name = course_name;
    }

    public student() {
    }
}

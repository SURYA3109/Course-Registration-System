package com.example.CourseRegistrationSystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class CourseRegistry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Auto increment
    private int id;

    private String name;
    private String email;
    private String courseName;

    public CourseRegistry(String name, String email, String courseName) {
        this.name = name;
        this.email = email;
        this.courseName = courseName;
    }
}

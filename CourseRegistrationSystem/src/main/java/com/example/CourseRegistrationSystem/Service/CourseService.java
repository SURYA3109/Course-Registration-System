package com.example.CourseRegistrationSystem.Service;

import com.example.CourseRegistrationSystem.Model.Course;
import com.example.CourseRegistrationSystem.Model.CourseRegistry;
import com.example.CourseRegistrationSystem.Repository.CourseRegistryRepository;
import com.example.CourseRegistrationSystem.Repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepository courseRepo;

    @Autowired
    CourseRegistryRepository courseRegistryRepo;

    public List<Course> getCourse() {
       return courseRepo.findAll();
    }


    public List<CourseRegistry> getEnrolledStudents() {
       return courseRegistryRepo.findAll();
    }

    public void registerCourse(String name, String email, String courseName) {
        CourseRegistry courseRegistry = new CourseRegistry(name,email,courseName);
         courseRegistryRepo.save(courseRegistry);
    }
}

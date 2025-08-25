package com.example.CourseRegistrationSystem.Controller;

import com.example.CourseRegistrationSystem.Model.Course;
import com.example.CourseRegistrationSystem.Model.CourseRegistry;
import com.example.CourseRegistrationSystem.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class CourseController {

    @Autowired
    CourseService courseService;

    @GetMapping("/courses")
    public List<Course> AvailableCourse()
    {
        return courseService.getCourse();
    }

    @GetMapping("/courses/enrolled")
    public List<CourseRegistry> enrolledCourse()
    {
        return courseService.getEnrolledStudents();
    }

    @PostMapping("/courses/registered")
    public String registerCourse(@RequestParam("name") String name,
                                 @RequestParam("email") String email,
                                 @RequestParam("courseName")  String courseName)
    {
        courseService.registerCourse(name,email,courseName);
        return "Succesfully added";
    }

}

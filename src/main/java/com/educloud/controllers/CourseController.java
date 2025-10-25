package com.educloud.controllers;
import com.educloud.service.CourseService;
import com.educloud.model.Course;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // Professor creates a course
    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        return courseService.createCourse(course);
    }

    // Students (or anyone) fetch all courses
    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }
}


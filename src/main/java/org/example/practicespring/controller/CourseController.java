package org.example.practicespring.controller;

import jakarta.validation.Valid;
import org.example.practicespring.dto.course.CourseDto;
import org.example.practicespring.entity.Course;
import org.example.practicespring.model.Response;
import org.example.practicespring.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public ResponseEntity<Response> getCourse(){
        return courseService.getCourse();
    }

    @PostMapping
    public ResponseEntity<Response> createCourse(@Valid @RequestBody CourseDto courseDto){
        return courseService.addCourse(courseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response> updateCourse(@Valid @RequestBody CourseDto payload, @PathVariable("id") Long id){
        return courseService.updateCourse(id, payload);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Response> deleteCourse(@PathVariable("id") Long id){
        return courseService.deleteCourse(id);
    }
}

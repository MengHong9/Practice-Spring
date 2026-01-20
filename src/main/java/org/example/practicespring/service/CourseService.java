package org.example.practicespring.service;

import org.example.practicespring.dto.course.CourseDto;
import org.example.practicespring.dto.course.CourseResponseDto;
import org.example.practicespring.entity.Course;
import org.example.practicespring.exception.ResourceNotFoundException;
import org.example.practicespring.mapper.CourseMapper;
import org.example.practicespring.model.Response;
import org.example.practicespring.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private  CourseRepository courseRepository;

    @Autowired
    private CourseMapper courseMapper;

    public ResponseEntity<Response> getCourse(){
        List<Course> courses = courseRepository.findAll();
        List<CourseResponseDto> dtos = courseMapper.toDtoList(courses);

        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "get user successfully" , dtos));
    }


    public ResponseEntity<Response> addCourse(CourseDto payload) {

        Course course = courseMapper.toEntity(payload);
        courseRepository.save(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(Response.success("201","success" , "add user successfully"));
    }

    public ResponseEntity<Response> updateCourse(Long id, CourseDto payload) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("This course not found with id : " + id));

        courseMapper.updateCourseFromEntity(existingCourse , payload);
        courseRepository.save(existingCourse);

        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "update course successfully"));
    }

    public ResponseEntity<Response> deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("This course not found with id : " + id));

        courseRepository.delete(course);
        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "delete course successfully"));
    }
}

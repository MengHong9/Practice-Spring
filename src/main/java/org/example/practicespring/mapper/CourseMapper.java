package org.example.practicespring.mapper;

import org.example.practicespring.dto.course.CourseDto;
import org.example.practicespring.dto.course.CourseResponseDto;
import org.example.practicespring.entity.Course;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CourseMapper {

    public Course toEntity(CourseDto dto){
        Course course = new Course();
//        course.setId(dto.getId());
        course.setCourseName(dto.getCourseName());
        course.setCoursePrice(dto.getCoursePrice());

        return course;
    }

    public CourseResponseDto toDto(Course entity){
        CourseResponseDto dto = new CourseResponseDto();
        dto.setId(entity.getId());
        dto.setCourseName(entity.getCourseName());
        dto.setCoursePrice(entity.getCoursePrice());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }

    public List<CourseResponseDto> toDtoList(List<Course> entities){
        if (entities == null || entities.isEmpty()){
            return new ArrayList<>();
        }

        return entities.stream().map(entity -> toDto(entity)).collect(Collectors.toList());
    }

    public void updateCourseFromEntity(Course entity, CourseDto dto){
        if (entity == null || dto == null) {
            return;
        }
        entity.setCourseName(dto.getCourseName());
        entity.setCoursePrice(dto.getCoursePrice());

    }
}

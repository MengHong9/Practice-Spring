package org.example.practicespring.mapper;

import org.example.practicespring.dto.student.StudentDto;
import org.example.practicespring.dto.student.StudentResponseDto;
import org.example.practicespring.dto.student.StudentUpdateDto;
import org.example.practicespring.entity.Student;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class StudentMapper {

    public Student toEntity(StudentDto dto){

        Student student = new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setPhone(dto.getPhone());

        return student;

    }

    public StudentResponseDto toDto(Student student){
        StudentResponseDto dto = new StudentResponseDto();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setPhone(student.getPhone());
        dto.setCreatedAt(student.getCreatedAt());
        dto.setUpdatedAt(student.getUpdatedAt());
        return dto;
    }

    public List<StudentResponseDto> toDtoList(List<Student> entities){
        if(entities == null || entities.isEmpty()){
            return new ArrayList<>();
        }

        return entities.stream().map(student -> toDto(student)).collect(Collectors.toList());

    }

    public void updateStudentFromEntity(Student entity, StudentUpdateDto dto){
        if (entity == null || dto == null) {
            return;
        }
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        entity.setPhone(dto.getPhone());
    }


}

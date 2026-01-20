package org.example.practicespring.mapper;

import org.example.practicespring.dto.teacher.TeacherDto;
import org.example.practicespring.dto.teacher.TeacherResponseDto;
import org.example.practicespring.entity.Teacher;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class TeacherMapper {

    public Teacher toEntity(TeacherDto dto) {
        Teacher teacher = new Teacher();

        teacher.setName(dto.getName());
        teacher.setEmail(dto.getEmail());
        teacher.setAge(dto.getAge());
        teacher.setPhone(dto.getPhone());
        return teacher;
    }

    public TeacherResponseDto toResponseDto(Teacher entity) {
        TeacherResponseDto dto = new TeacherResponseDto();

        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setEmail(entity.getEmail());
        dto.setAge(entity.getAge());
        dto.setPhone(entity.getPhone());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }

    public List<TeacherResponseDto> toDtoList(List<Teacher> entities) {
        if (entities == null || entities.isEmpty()) {
            return new ArrayList<>();
        }

        return entities.stream().map(student -> toResponseDto(student)).collect(Collectors.toList());
    }


    public void updateTeacher(Teacher entities , TeacherDto dto) {
        if (entities == null || dto == null) {
            return;
        }
        entities.setName(dto.getName());
        entities.setEmail(dto.getEmail());
        entities.setAge(dto.getAge());
        entities.setPhone(dto.getPhone());
    }
}

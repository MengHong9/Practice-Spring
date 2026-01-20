package org.example.practicespring.service;

import org.example.practicespring.dto.teacher.TeacherDto;
import org.example.practicespring.dto.teacher.TeacherResponseDto;
import org.example.practicespring.entity.Teacher;
import org.example.practicespring.exception.ResourceNotFoundException;
import org.example.practicespring.mapper.TeacherMapper;
import org.example.practicespring.model.Response;
import org.example.practicespring.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private TeacherMapper teacherMapper;

    public ResponseEntity<Response> getData() {
        List<Teacher> teacher = teacherRepository.findAll();
        List<TeacherResponseDto> dtos = teacherMapper.toDtoList(teacher);

        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "get user successfully" , dtos));
    }

    public ResponseEntity<Response> addTeacher(TeacherDto payload) {
        if (teacherRepository.existsByName(payload.getName())) {
            throw new ResourceNotFoundException("This name is already exist with that name"+ payload.getName());
        }

        Teacher newTeacher = teacherMapper.toEntity(payload);
        teacherRepository.save(newTeacher);

        return ResponseEntity.status(HttpStatus.CREATED).body(Response.success("201","success" , "created data successfully"));
    }

    public ResponseEntity<Response> updateTeacher(Long id, TeacherDto payload) {
        Teacher existingTeacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("This teacher not found with id : " + id));

        teacherMapper.updateTeacher(existingTeacher, payload);
        teacherRepository.save(existingTeacher);

        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "updated data successfully"));
    }

    public ResponseEntity<Response> deleteTeacher(Long id) {
        Teacher existingTeacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("This teacher not found with id : " + id));

        teacherRepository.delete(existingTeacher);

        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "deleted data successfully"));

    }

    public ResponseEntity<Response> searchTeachByName(String name) {
        List<Teacher> teacher = teacherRepository.findByNameContainingIgnoreCase(name);
        if (teacher.isEmpty()){
            throw new ResourceNotFoundException("This teacher not found with name : " + name);
        }
        List<TeacherResponseDto> dtos = teacherMapper.toDtoList(teacher);

        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "search teacher successfully", dtos));
    }


}

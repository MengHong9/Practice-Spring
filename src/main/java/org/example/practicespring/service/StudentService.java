package org.example.practicespring.service;

import org.example.practicespring.dto.student.StudentDto;
import org.example.practicespring.dto.student.StudentResponseDto;
import org.example.practicespring.dto.student.StudentUpdateDto;
import org.example.practicespring.exception.DuplicateException;
import org.example.practicespring.exception.ResourceNotFoundException;
import org.example.practicespring.mapper.StudentMapper;
import org.example.practicespring.entity.Student;
import org.example.practicespring.model.Response;
import org.example.practicespring.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    @Autowired
    private StudentMapper mapper;

    public ResponseEntity<Response> getStudent(){
        List<Student> students = repository.findAll();
        List<StudentResponseDto> dtos = mapper.toDtoList(students);
        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "get user successfully" , students));
    }


    public ResponseEntity<Response> addStudent(StudentDto payload) {

        if (repository.existsByName(payload.getName())) {
            throw new DuplicateException("This student is already exists with name : "+payload.getName());
        }

        if (repository.existsByEmail(payload.getEmail())) {
            throw new DuplicateException("This student is already exists with email : "+payload.getEmail());
        }

        if (repository.existsByPhone(payload.getPhone())) {
            throw new DuplicateException("This student is already exists with phone : "+payload.getPhone());
        }


        Student newStudent = mapper.toEntity(payload);

        repository.save(newStudent);

        return ResponseEntity.status(HttpStatus.CREATED).body(Response.success("201","success" , "created data successfully"));
    }

    public ResponseEntity<Response> updateStudent(Long id , StudentUpdateDto dto) {
        Student existingStudent = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("This student not found with id : " + id));


        mapper.updateStudentFromEntity(existingStudent, dto);
        repository.save(existingStudent);

        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "updated data successfully"));

    }

    public ResponseEntity<Response> deleteStudent(Long id) {
        Student existingStudent = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("This student not found with id : " + id));
        repository.delete(existingStudent);

        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "deleted data successfully"));
    }

    public ResponseEntity<Response> changeName(Long id , Student student) {
        Student existingStudent = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("This student not found with id : " + id));


        existingStudent.setName(student.getName());

        repository.save(existingStudent);
        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "patched data successfully"));
    }

    public ResponseEntity<Response> searchStudentByName(String name) {
        List<Student> students = (List<Student>) repository.findByNameContainingIgnoreCase(name);

        if (students.isEmpty()) {
            throw new ResourceNotFoundException("No students found with name : " + name);
        }

        List<StudentResponseDto> dtos = mapper.toDtoList(students);

        return ResponseEntity.status(HttpStatus.OK)
                .body(Response.success("200","success", "search student successfully", dtos));
    }



}

package org.example.practicespring.controller;


import jakarta.validation.Valid;
import org.example.practicespring.dto.student.StudentDto;
import org.example.practicespring.dto.student.StudentUpdateDto;
import org.example.practicespring.entity.Student;
import org.example.practicespring.model.Response;
import org.example.practicespring.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {


    @Autowired
    private StudentService studentService;

    @GetMapping
    public ResponseEntity<Response> getStudents() {
        return studentService.getStudent();
    }

    @PostMapping
    public ResponseEntity<Response> addStudent(@Valid @RequestBody StudentDto payload) {
       return studentService.addStudent(payload);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response> updateStudent(@PathVariable("id") Long id, @Valid @RequestBody StudentUpdateDto student) {
        return studentService.updateStudent(id , student);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Response> deleteStudent(@PathVariable("id") Long id) {
        return studentService.deleteStudent(id);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Response> patchStudent(@PathVariable("id") Long id, @RequestBody Student student) {
        return studentService.changeName(id , student);
    }

    @GetMapping("/search")
    public ResponseEntity<Response> searchStudentByName(@RequestParam String name) {
        return studentService.searchStudentByName(name);
    }

}

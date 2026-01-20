package org.example.practicespring.controller;


import jakarta.validation.Valid;
import org.example.practicespring.dto.teacher.TeacherDto;
import org.example.practicespring.model.Response;
import org.example.practicespring.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teachers")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @GetMapping
    public ResponseEntity<Response> getTeachers() {
        return teacherService.getData();
    }

    @PostMapping
    public ResponseEntity<Response> createTeacher(@Valid @RequestBody TeacherDto payload) {
        return teacherService.addTeacher(payload);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response> modifyTeacher(@PathVariable("id") Long id, @Valid @RequestBody TeacherDto payload) {
        return teacherService.updateTeacher(id, payload);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Response> deleteTeacher(@PathVariable("id") Long id) {
        return teacherService.deleteTeacher(id);
    }

    @GetMapping("/search")
    public ResponseEntity<Response> getTeachersBySearch(@RequestParam String name) {
        return teacherService.searchTeachByName(name);
    }
}

package org.example.practicespring.repository;

import org.example.practicespring.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Boolean existsByName(String name);
    Boolean existsByEmail(String email);
    Boolean existsByPhone(String phone);

    List<Student> findByNameContainingIgnoreCase(String name);
}

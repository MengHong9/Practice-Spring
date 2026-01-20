package org.example.practicespring.repository;

import org.example.practicespring.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    Boolean existsByName(String name);

    List<Teacher> findByNameContainingIgnoreCase(String name);
}

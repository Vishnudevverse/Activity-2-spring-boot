package com.example.student_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.student_management_system.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    // JpaRepository<EntityType, PrimaryKeyType>
    // All CRUD methods (save, findById, findAll, deleteById, etc.) are inherited.
}
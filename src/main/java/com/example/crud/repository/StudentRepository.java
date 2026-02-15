package com.example.crud.repository;

import com.example.crud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // JpaRepository provides built-in methods for CRUD operations:
    // - save(), findById(), findAll(), deleteById(), count(), existsById()

    // Custom query method to find student by email
    Optional<Student> findByEmail(String email);
}


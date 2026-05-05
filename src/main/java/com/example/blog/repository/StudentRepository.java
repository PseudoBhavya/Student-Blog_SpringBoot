package com.example.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.blog.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
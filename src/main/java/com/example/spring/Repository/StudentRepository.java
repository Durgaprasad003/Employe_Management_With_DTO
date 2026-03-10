package com.example.spring.Repository;

import com.example.spring.entity.student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<student,Long> {
}

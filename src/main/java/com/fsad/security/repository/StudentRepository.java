package com.fsad.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fsad.security.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
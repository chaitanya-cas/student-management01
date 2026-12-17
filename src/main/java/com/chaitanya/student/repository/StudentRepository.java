package com.chaitanya.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chaitanya.student.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
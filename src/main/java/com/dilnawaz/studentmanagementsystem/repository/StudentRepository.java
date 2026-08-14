package com.dilnawaz.studentmanagementsystem.repository;

import com.dilnawaz.studentmanagementsystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findByNameContainingIgnoreCase(String name);

}
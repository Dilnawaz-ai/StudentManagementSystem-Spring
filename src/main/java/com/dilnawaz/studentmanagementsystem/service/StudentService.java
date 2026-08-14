package com.dilnawaz.studentmanagementsystem.service;

import com.dilnawaz.studentmanagementsystem.entity.Student;
import com.dilnawaz.studentmanagementsystem.exception.StudentNotFoundException;
import com.dilnawaz.studentmanagementsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(int id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public void deleteStudent(int id) {

    Student student = studentRepository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException(id));

    studentRepository.delete(student);
}

    // UPDATE
    public Student updateStudent(int id, Student updatedStudent) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        student.setName(updatedStudent.getName());
        student.setEmail(updatedStudent.getEmail());
        student.setCourse(updatedStudent.getCourse());

        return studentRepository.save(student);
    }
    public List<Student> searchStudentsByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }
    public Page<Student> getStudentsWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return studentRepository.findAll(pageable);
    }
    public Page<Student> getStudentsWithPagination(
        int page, int size, String sortBy) {

    Pageable pageable =
            PageRequest.of(page, size, Sort.by(sortBy));

    return studentRepository.findAll(pageable);
}
}
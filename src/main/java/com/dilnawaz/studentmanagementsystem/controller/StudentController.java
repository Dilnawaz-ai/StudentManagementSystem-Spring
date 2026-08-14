package com.dilnawaz.studentmanagementsystem.controller;

import com.dilnawaz.studentmanagementsystem.dto.StudentRequest;
import com.dilnawaz.studentmanagementsystem.dto.StudentResponse;
import com.dilnawaz.studentmanagementsystem.entity.Student;
import com.dilnawaz.studentmanagementsystem.service.StudentService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.CrossOrigin;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.*;
import com.dilnawaz.studentmanagementsystem.dto.ApiResponse;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public StudentResponse addStudent(
            @Valid @RequestBody StudentRequest request) {

        Student student = new Student(
                0,
                request.getName(),
                request.getEmail(),
                request.getCourse()
        );

        Student savedStudent = studentService.addStudent(student);

        return new StudentResponse(
                savedStudent.getId(),
                savedStudent.getName(),
                savedStudent.getEmail(),
                savedStudent.getCourse()
        );
    }

   @GetMapping
   public ApiResponse<List<StudentResponse>> getAllStudents() {
   
       List<StudentResponse> students = studentService.getAllStudents()
               .stream()
               .map(student -> new StudentResponse(
                       student.getId(),
                       student.getName(),
                       student.getEmail(),
                       student.getCourse()
               ))
               .toList();
   
       return new ApiResponse<>(
               true,
               "Students fetched successfully",
               students
       );
   }

    @GetMapping("/{id}")
    public StudentResponse getStudentById(@PathVariable int id) {

        Student student = studentService.getStudentById(id);

            return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse()
            );
    }

    @PutMapping("/{id}")
    public StudentResponse updateStudent(
        @PathVariable int id,
        @Valid @RequestBody StudentRequest request) {

        Student student = new Student(
            id,
            request.getName(),
            request.getEmail(),
            request.getCourse()
    );

    Student updatedStudent = studentService.updateStudent(id, student);

        return new StudentResponse(
            updatedStudent.getId(),
            updatedStudent.getName(),
            updatedStudent.getEmail(),
            updatedStudent.getCourse()
    );
}

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }
    @GetMapping("/search")
    public List<StudentResponse> searchStudents(@RequestParam String name) {
    
        return studentService.searchStudentsByName(name)
                .stream()
                .map(student -> new StudentResponse(
                        student.getId(),
                        student.getName(),
                        student.getEmail(),
                        student.getCourse()
                ))
                .toList();
    }
    @GetMapping("/page")
    public List<StudentResponse> getStudentsWithPagination(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortBy) {
    
        return studentService
                .getStudentsWithPagination(page, size, sortBy)
                .getContent()
                .stream()
                .map(student -> new StudentResponse(
                        student.getId(),
                        student.getName(),
                        student.getEmail(),
                        student.getCourse()
                ))
                .toList();
    }
}
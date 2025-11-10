package com.example.StudentCrud.controller;

import com.example.StudentCrud.model.Student;
import com.example.StudentCrud.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("students")
    public List<Student> getStudents(){

        return  studentService.getStudents();
    }

    @GetMapping("students/{rollno}")
    public Student getStudentByRollno(@PathVariable("rollno") Long rollno){
        return studentService.getStudentByRollno(rollno);
    }

    @PostMapping("students")
    public String addStudent(@RequestBody Student student){
       studentService.addStudent(student);
       return "Student Successfully Added";
    }

   @PutMapping("students")
    public String UpdateStudent(@RequestBody Student student){
        studentService.updateStudent(student);
        return "Student Updated Successfully";
    }

    @DeleteMapping("students/{rollno}")
    public String DeleteStudent(@PathVariable("rollno") Long rollno){
        studentService.deleteStudent(rollno);
        return "Student Deleted Successfully";
    }
}

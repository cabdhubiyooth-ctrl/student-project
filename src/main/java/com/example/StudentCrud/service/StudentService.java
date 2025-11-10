package com.example.StudentCrud.service;

import com.example.StudentCrud.model.Student;
import com.example.StudentCrud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentByRollno(Long rollno) {
        return studentRepository.findById(rollno)
                .orElseThrow(() -> new RuntimeException("Student not found with rollno: " + rollno));
    }

    public void addStudent(Student student) {
        studentRepository.save(student);
    }

    public void updateStudent(Student updatedStudent) {
        Student existingStudent = studentRepository.findById(updatedStudent.getRollno())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setGender(updatedStudent.getGender());
        existingStudent.setTechnology(updatedStudent.getTechnology());

        studentRepository.save(existingStudent);  // ✅ Update managed entity
    }


    public void deleteStudent(Long rollno) {
        studentRepository.deleteById(rollno);
    }
}

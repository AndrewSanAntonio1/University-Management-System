package com.project.universitymanagementsystem.Services.ServicesImpl;

import com.project.universitymanagementsystem.Entity.Student;
import com.project.universitymanagementsystem.Repository.StudentRepository;
import com.project.universitymanagementsystem.Services.Services.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class StudentServicesImplementation implements StudentServices {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student saveDetails(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
    }

    @Override
    public Student updateDetails(Student student, Long id) {
        Student existingStudent = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        existingStudent.setStatus(student.getStatus());
        existingStudent.setCourse(student.getCourse());
        existingStudent.setYearLevel(student.getYearLevel());
        existingStudent.setUpdatedAt(student.getUpdatedAt());
        existingStudent.setHashedPassword(student.getHashedPassword());
        return studentRepository.save(existingStudent);
    }

    @Override
    public Student deleteStudentById(Long id) {
        Student existingStudent = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        studentRepository.delete(existingStudent);
        return existingStudent;
    }
}

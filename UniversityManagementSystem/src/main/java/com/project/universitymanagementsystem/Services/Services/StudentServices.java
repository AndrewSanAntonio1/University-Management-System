package com.project.universitymanagementsystem.Services.Services;

import com.project.universitymanagementsystem.Entity.Student;

import java.util.List;

public interface StudentServices {
    public Student saveDetails(Student student);
    public List<Student> getAllStudents();
    public Student getStudentById(Long id);
    public Student updateDetails(Student student,Long id);
    public Student deleteStudentById(Long id);
}

package com.project.universitymanagementsystem.Services.Services;

import com.project.universitymanagementsystem.Entity.Course;
import com.project.universitymanagementsystem.Entity.Student;

import java.util.List;

public interface CourseServices {
    public Course saveDetails(Course course);
    public List<Course> getAllStudents();
    public Course getStudentById(Long id);
    public Course updateDetails(Course course,Long id);
    public Course deleteStudentById(Long id);
}

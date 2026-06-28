package com.project.universitymanagementsystem.Services.Services;

import com.project.universitymanagementsystem.Entity.Department;

import java.util.List;

public interface DepartmentServices {
    public Department saveDetails(Department department);
    public List<Department> getAllStudents();
    public Department getStudentById(Long id);
    public Department updateDetails(Department department,Long id);
    public Department deleteStudentById(Long id);
}

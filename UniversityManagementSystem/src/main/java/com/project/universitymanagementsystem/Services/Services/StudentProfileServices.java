package com.project.universitymanagementsystem.Services.Services;

import com.project.universitymanagementsystem.Entity.Student;
import com.project.universitymanagementsystem.Entity.StudentProfile;

import java.util.Set;

public interface StudentProfileServices {
    public StudentProfile saveDetails(String studentId, StudentProfile profile);
    public StudentProfile getDetails(String studentId);
    public StudentProfile updateDetails(String studentId, StudentProfile profile);
    public StudentProfile deleteDetails(String studentId);
}

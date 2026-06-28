package com.project.universitymanagementsystem.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.naming.Name;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Data
@Table(name = "student_db")
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private String hashedPassword;
    private String status;
    private String course;
    private String yearLevel;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    @OneToOne(mappedBy = "student_db")
    private StudentProfile studentProfile;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToMany
    @JoinTable(name = "student_courses",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> courses;

    public void setStatus(String status) {
        if (status == null) {
            throw new IllegalArgumentException("Invalid status");
        }
        switch (status) {
            case "ACTIVE":
            case "INACTIVE":
            case "ENROLLED":
            case "GRADUATED":
            case "DROPPED":
            case "WITHDRAWN":
            case "LEAVE_OF_ABSENCE":
            case "SUSPENDED":
            case "EXPELLED":
            case "TRANSFERRED":
                this.status = status.toUpperCase();
                break;
            default:
                throw new IllegalArgumentException("Invalid status");
        }
    }
}

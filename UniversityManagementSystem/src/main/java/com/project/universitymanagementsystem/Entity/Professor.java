package com.project.universitymanagementsystem.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "professor_db")
@NoArgsConstructor
@AllArgsConstructor
public class Professor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeId;

    private String firstName;
    private String lastName;
    private String email;
    private String password;

    private String department;
    private String specialization;
    private String position;
    private String academicRank;

    private String employmentType; // Full-time, Part-time, Contractual

    private LocalDate hireDate;

    private String status; // Active, On Leave, Resigned, Retired

    private String officeRoom;
    private String officeHours;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public void setStatus(String status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        switch (status) {
            case "Active":
            case "On leave":
            case "Resigned":
            case "Retired":
                this.status = status;
                break;
            default:
                throw new IllegalArgumentException("Invalid status");
        }
    }
}

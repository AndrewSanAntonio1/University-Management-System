package com.project.universitymanagementsystem.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.aot.generate.DefaultGenerationContext;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Data
@Table(name = "course")
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String courseCode;
    private String courseName;
    private String description;

    private Integer durationYears;
    private Integer totalUnits;

    private String degreeType; // BS, BA, MS, PhD, etc.

    private String status; // Active, Inactive

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @ManyToMany(mappedBy = "courses")
    private Set<Student> students;

    public void setDegreeType(String degreeType) {
        if (degreeType == null) {
            throw new IllegalArgumentException("degreeType cannot be null");
        }
        switch(degreeType) {
            case "BS":
            case "BA":
            case "MS":
            case "MA":
            case "PHD":
                this.degreeType = degreeType.toUpperCase();
                break;
            default:
                throw new IllegalArgumentException("Invalid degree type.");
        }
    }
    public void setStatus(String status) {
        if (status == null) {
            throw new IllegalArgumentException("status cannot be null");
        }
        switch(status) {
            case "Active":
                this.status = "Active";
                break;
            case "Inactive":
                this.status = "Inactive";
                break;
            default:
                throw new IllegalArgumentException("Invalid status.");
        }
    }
}

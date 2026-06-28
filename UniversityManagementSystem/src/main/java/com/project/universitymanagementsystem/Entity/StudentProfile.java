package com.project.universitymanagementsystem.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "student_profile")
@NoArgsConstructor
@AllArgsConstructor
public class StudentProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String profilePhoto;

    private String middleName;
    private String suffix;
    private String nickname;

    private LocalDate dateOfBirth;
    private String placeOfBirth;
    private String gender;
    private String nationality;
    private String citizenship;
    private String religion;
    private String civilStatus;

    private String bloodType;
    private Double height;
    private Double weight;

    private String phoneNumber;
    private String alternatePhoneNumber;

    private String homeAddress;
    private String currentAddress;
    private String city;
    private String province;
    private String postalCode;
    private String country;

    private String emergencyContactName;
    private String emergencyContactNumber;
    private String emergencyContactRelationship;

    private String fatherName;
    private String motherName;

    private String guardianName;
    private String guardianContactNumber;
    private String guardianAddress;

    private String medicalConditions;
    private String allergies;

    private String remarks;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;
}

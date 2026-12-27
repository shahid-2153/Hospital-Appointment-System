package com.abhinav.hospital.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "doctors", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
public class Doctor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Size(min = 2, max = 80)
    private String fullName;
    @NotBlank @Size(min = 2, max = 80)
    private String department;
    @Email @NotBlank
    @Column(nullable = false, unique = true)
    private String email;

    public Doctor() {}
    public Doctor(String fullName, String department, String email) {
        this.fullName = fullName; this.department = department; this.email = email;
    }
    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

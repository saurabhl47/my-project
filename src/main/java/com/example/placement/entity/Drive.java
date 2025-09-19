package com.example.placement.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "drives")
public class Drive {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "drive_seq")
    @SequenceGenerator(name = "drive_seq", sequenceName = "DRIVES_SEQ", allocationSize = 1)
    private Long id;

    private String companyName;

    @Lob
    private String jd; // job description

    private LocalDate dateOfDrive;
    private String location;
    
    private double salary;
    
    private String criteria;
    private Long createdBy;

    // Constructors
    public Drive() {}

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getJd() { return jd; }
    public void setJd(String jd) { this.jd = jd; }
    public LocalDate getDateOfDrive() { return dateOfDrive; }
    public void setDateOfDrive(LocalDate dateOfDrive) { this.dateOfDrive = dateOfDrive; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getCriteria() { return criteria; }
    public void setCriteria(String criteria) { this.criteria = criteria; }
    public Long getCreatedBy() { return createdBy; }
    public void setCreatedBy(Long createdBy) { this.createdBy = createdBy; }
}
package com.example.crud.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "students")
@Getter
@Setter
public class Student {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    
    private String email;
    
    private String phone;
    
    private String course;
    
    private Integer age;
    
    // Default constructor (required by JPA)
    public Student() {
    }
    

    // Parameterized constructor
    public Student(String name, String email, String phone, String course, Integer age) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.course = course;
        this.age = age;
    }
}

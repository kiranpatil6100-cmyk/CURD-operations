package com.example.crud.service;

import com.example.crud.entity.Student;
import com.example.crud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    // CREATE - Add a new student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }
    
    // READ - Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    // READ - Get student by ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }
    
    // UPDATE - Update an existing student
    public Student updateStudent(Long id, Student studentDetails) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        
        student.setName(studentDetails.getName());
        student.setEmail(studentDetails.getEmail());
        student.setPhone(studentDetails.getPhone());
        student.setCourse(studentDetails.getCourse());
        student.setAge(studentDetails.getAge());
        
        return studentRepository.save(student);
    }
    
    // DELETE - Delete a student
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }
    
    // READ - Get student by email (custom query)
    public Optional<Student> getStudentByEmail(String email) {
        return studentRepository.findById(Long.valueOf(email));
//                .orElse(Optional.of(Optional.empty()));
    }
}

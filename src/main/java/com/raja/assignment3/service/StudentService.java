package com.raja.assignment3.service;

import com.raja.assignment3.entity.Student;
import com.raja.assignment3.exception.StudentNotFoundException;
import com.raja.assignment3.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id: " + id));
    }

    public Student updateStudent(
            Long id,
            Student student) {

        Student existing =
                repository.findById(id)
                        .orElseThrow(() ->
                                new StudentNotFoundException(
                                        "Student not found with id: " + id));

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setDepartment(student.getDepartment());

        return repository.save(existing);
    }

    public void deleteStudent(Long id) {

        Student student =
                repository.findById(id)
                        .orElseThrow(() ->
                                new StudentNotFoundException(
                                        "Student not found with id: " + id));

        repository.delete(student);
    }
}
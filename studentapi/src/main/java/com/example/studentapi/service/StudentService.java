package com.example.studentapi.service;

import com.example.studentapi.entity.Student;
import com.example.studentapi.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    // CREATE
    public Student saveStudent(Student student) {

        return repository.save(student);
    }

    // READ ALL
    public List<Student> getAllStudents() {

        return repository.findAll();
    }

    // READ BY ID
    public Student getStudentById(Long id) {

        return repository.findById(id).orElse(null);
    }

    // UPDATE
    public Student updateStudent(Long id,
                                 Student student) {

        Student existingStudent =
                repository.findById(id).orElse(null);

        if(existingStudent != null) {

            existingStudent.setName(student.getName());

            existingStudent.setCourse(student.getCourse());

            existingStudent.setAge(student.getAge());

            return repository.save(existingStudent);
        }

        return null;
    }

    // DELETE
    public void deleteStudent(Long id) {

        repository.deleteById(id);
    }
}
package org.techcoder.service;

import org.springframework.stereotype.Service;
import org.techcoder.entity.Student;
import org.techcoder.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq) {
        Student studentresp = studentRepository.save(studentReq);
        return studentresp;
    }

    public Student getStudent(Long id) {
        return studentRepository.findById(id);
    }

    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }
}

package com.example.placement.service.impl;

import com.example.placement.entity.Student;
import com.example.placement.entity.User;
import com.example.placement.repository.StudentRepository;
import com.example.placement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student createForUser(User user) {
        Student s = new Student();
        s.setUser(user);
        return studentRepository.save(s);
    }

    @Override
    public Student findByUser(User user) {
        return studentRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Student not found for user: " + user.getUsername()));
    }

    @Override
    public Student update(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public void updateResumePath(Long studentId, String path) {
        studentRepository.updateResumePath(studentId, path);
    }

    @Override
    public void updateProfilePicPath(Long studentId, String path) {
        studentRepository.updateProfilePic(studentId, path);
    }

    @Override
    public void updateBio(Long studentId, String bio) {
        studentRepository.updateBio(studentId, bio);
    }
}

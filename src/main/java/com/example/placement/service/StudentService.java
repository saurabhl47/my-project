package com.example.placement.service;

import com.example.placement.entity.Student;
import com.example.placement.entity.User;

public interface StudentService {
    Student createForUser(User user);
    Student findByUser(User user);
    Student update(Student student);

    void updateResumePath(Long studentId, String path);

    // Add these two
    void updateProfilePicPath(Long studentId, String path);
    void updateBio(Long studentId, String bio);
}

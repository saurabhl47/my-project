package com.example.placement.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.repository.query.Param;

import com.example.placement.entity.Student;
import com.example.placement.entity.User;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByUser(User user);

    @Transactional
    @Modifying
    @Query("UPDATE Student s SET s.bio = :bio WHERE s.id = :id")
    void updateBio(@Param("id") Long id, @Param("bio") String bio);

    @Transactional
    @Modifying
    @Query("UPDATE Student s SET s.profilePicPath = :path WHERE s.id = :id")
    void updateProfilePic(@Param("id") Long id, @Param("path") String path);

    @Transactional
    @Modifying
    @Query("UPDATE Student s SET s.resumePath = :path WHERE s.id = :id")
    void updateResumePath(@Param("id") Long id, @Param("path") String path);
}

package com.example.placement.repository;

import com.example.placement.entity.Skill;
import com.example.placement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface SkillRepository extends JpaRepository<Skill, Long> {
    List<Skill> findByStudent(Student student);

    @Transactional
    void deleteByStudentAndName(Student student, String name);
}

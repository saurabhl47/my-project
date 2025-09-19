package com.example.placement.service;

import com.example.placement.entity.Skill;
import com.example.placement.entity.Student;
import java.util.List;

public interface SkillService {
    List<Skill> getSkillsByStudent(Student student);
    Skill addSkill(Student student, Skill skill);
    void deleteSkill(Student student, String name);
}

package com.example.placement.service.impl;

import com.example.placement.entity.Skill;
import com.example.placement.entity.Student;
import com.example.placement.repository.SkillRepository;
import com.example.placement.service.SkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillServiceImpl implements SkillService {

    @Autowired
    private SkillRepository skillRepository;

    @Override
    public List<Skill> getSkillsByStudent(Student student) {
        return skillRepository.findByStudent(student);
    }

    @Override
    public Skill addSkill(Student student, Skill skill) {
        Skill newSkill = new Skill();
        newSkill.setName(skill.getName());
        newSkill.setRating(skill.getRating()); // ⭐ make sure rating is stored
        newSkill.setStudent(student);
        return skillRepository.save(newSkill);
    }

    @Override
    public void deleteSkill(Student student, String skillName) {
        skillRepository.deleteByStudentAndName(student, skillName);
    }
}

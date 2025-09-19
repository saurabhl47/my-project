package com.example.placement.controller;

import com.example.placement.dto.StudentDTO;
import com.example.placement.entity.Application;
import com.example.placement.entity.Skill;
import com.example.placement.entity.Student;
import com.example.placement.entity.User;
import com.example.placement.repository.ApplicationRepository;
import com.example.placement.service.SkillService;
import com.example.placement.service.StudentService;
import com.example.placement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;
import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired private StudentService studentService;
    @Autowired private UserService userService;
    @Autowired private ApplicationRepository applicationRepository;
    @Autowired private SkillService skillService;

    @Value("${placement.upload.dir}")
    private String uploadDir;

    /* ---------------- PROFILE ---------------- */
    @GetMapping("/profile")
    public ResponseEntity<StudentDTO> getProfile(Principal principal) {
        User u = userService.findByUsername(principal.getName());
        Student s = studentService.findByUser(u);
        return ResponseEntity.ok(toDTO(s, u));
    }

    @PutMapping("/profile")
    public ResponseEntity<StudentDTO> updateProfile(
            Principal principal,
            @RequestBody StudentDTO dto
    ) {
        User u = userService.findByUsername(principal.getName());
        Student s = studentService.findByUser(u);

        // Update fields
        s.setFullName(dto.getFullName());
        s.setEmail(dto.getEmail());
        s.setPhone(dto.getPhone());
        s.setBatch(dto.getBatch());
        s.setCollege(dto.getCollege());
        s.setBio(dto.getBio());
        s.setProfilePicPath(dto.getProfilePicPath());

        Student updated = studentService.update(s);
        return ResponseEntity.ok(toDTO(updated, u));
    }

    /* ---------------- RESUME UPLOAD ---------------- */
    @PostMapping(value = "/profile/resume", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadResume(
            Principal principal,
            @RequestParam("file") MultipartFile file
    ) throws Exception {
        User u = userService.findByUsername(principal.getName());
        Student s = studentService.findByUser(u);

        Path dir = Paths.get(uploadDir);
        if (!Files.exists(dir)) Files.createDirectories(dir);

        String filename = "resume_" + s.getId() + "_" + System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path target = dir.resolve(filename);

        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        studentService.updateResumePath(s.getId(), target.toAbsolutePath().toString());

        return ResponseEntity.ok(Map.of("path", target.toAbsolutePath().toString()));
    }

    /* ---------------- PROFILE PICTURE UPLOAD ---------------- */
    @PostMapping(value = "/profile/picture", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadProfilePic(
            Principal principal,
            @RequestParam("file") MultipartFile file
    ) throws Exception {
        User u = userService.findByUsername(principal.getName());
        Student s = studentService.findByUser(u);

        Path dir = Paths.get(uploadDir);
        if (!Files.exists(dir)) Files.createDirectories(dir);

        String filename = "profile_" + s.getId() + "_" + System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path target = dir.resolve(filename);

        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        studentService.updateProfilePicPath(s.getId(), target.toAbsolutePath().toString());

        return ResponseEntity.ok(Map.of("path", target.toAbsolutePath().toString()));
    }

    /* ---------------- APPLICATIONS ---------------- */
    @GetMapping("/applications")
    public ResponseEntity<?> getMyApplications(Principal principal) {
        User u = userService.findByUsername(principal.getName());
        Student s = studentService.findByUser(u);
        List<Application> applications = applicationRepository.findByStudent(s);
        return ResponseEntity.ok(applications);
    }

    /* ---------------- SKILLS ---------------- */
    @GetMapping("/skills")
    public ResponseEntity<List<Skill>> getSkills(Principal principal) {
        User u = userService.findByUsername(principal.getName());
        Student s = studentService.findByUser(u);
        return ResponseEntity.ok(skillService.getSkillsByStudent(s));
    }

    @PostMapping("/skills")
    public ResponseEntity<Skill> addSkill(
            Principal principal,
            @RequestBody Skill skill
    ) {
        User u = userService.findByUsername(principal.getName());
        Student s = studentService.findByUser(u);
        Skill saved = skillService.addSkill(s, skill);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/skills/{name}")
    public ResponseEntity<?> deleteSkill(
            Principal principal,
            @PathVariable String name
    ) {
        User u = userService.findByUsername(principal.getName());
        Student s = studentService.findByUser(u);
        skillService.deleteSkill(s, name);
        return ResponseEntity.noContent().build();
    }

    /* ---------------- PRIVATE MAPPER ---------------- */
    private StudentDTO toDTO(Student s, User u) {
        return new StudentDTO(
                s.getId(),
                u.getUsername(),
                s.getFullName(),
                s.getEmail(),
                s.getPhone(),
                s.getResumePath(),
                s.getBatch(),
                s.getCollege(),
                s.getBio(),
                s.getProfilePicPath()
        );
    }
}

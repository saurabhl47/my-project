import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarStudentComponent } from '../navbar-student/navbar-student';
import { Api, Skill } from '../api';

@Component({
  selector: 'app-skills',
  templateUrl: './skills.html',
  styleUrls: ['./skills.css'],
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarStudentComponent]
})
export class SkillsComponent implements OnInit {
  username = 'Student';  
  newSkill = '';
  newRating: number | null = null;
  skills: Skill[] = [];
  error = '';
  success = '';

  constructor(private api: Api) {}

  ngOnInit() {
    this.loadSkills();
    this.api.getMe().subscribe({
      next: (me: any) => this.username = me.username,
      error: () => {}
    });
  }

  /** Load skills from backend */
  loadSkills() {
    this.api.getSkills().subscribe({
      next: (data) => {
        this.skills = data;
      },
      error: () => {
        this.error = 'Failed to load skills';
      }
    });
  }

  /** Add new skill instantly */
  addSkill() {
    this.error = '';
    this.success = '';

    if (!this.newSkill || !this.newRating) {
      this.error = 'Please enter a skill and rating';
      return;
    }

    const skill: Skill = { name: this.newSkill.trim(), rating: this.newRating };

    this.api.addSkill(skill).subscribe({
      next: (savedSkill) => {
        this.skills.push(savedSkill); // instantly update UI
        this.success = 'Skill added!';
        this.newSkill = '';
        this.newRating = null;
      },
      error: () => {
        this.error = 'Failed to add skill';
      }
    });
  }

  /** Delete skill instantly */
  deleteSkill(skill: Skill) {
    this.api.deleteSkill(skill.name).subscribe({
      next: () => {
        this.skills = this.skills.filter(s => s.name !== skill.name);
        this.success = 'Skill deleted!';
      },
      error: () => {
        this.error = 'Failed to delete skill';
      }
    });
  }
}

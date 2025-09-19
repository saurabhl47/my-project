import { Component, OnInit } from '@angular/core';
import { Api } from '../api';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NavbarStudentComponent } from '../navbar-student/navbar-student';

@Component({
  selector: 'app-student-profile',
  templateUrl: './student-profile.html',
  styleUrls: ['./student-profile.css'],
  standalone: true,
  imports: [CommonModule, FormsModule, NavbarStudentComponent]
})
export class StudentProfile implements OnInit {
  student: any = {
    fullName: '',
    email: '',
    phone: '',
    batch: '',
    college: '',
    resumePath: '',
    profilePicPath: '',
    bio: ''
  };
  success = '';
  error = '';
  username = '';
  mode: 'fill' | 'view' | 'edit' = 'fill';

  constructor(private api: Api, private router: Router) {}

  ngOnInit() {
    this.api.getMe().subscribe({
      next: (me: any) => this.username = me.username
    });
    this.loadProfile();
  }

  loadProfile() {
    this.api.getProfile().subscribe({
      next: (data: any) => {
        this.student = {
          ...this.student, // default fields
          ...data          // overwrite with API data
        };
        this.mode = (this.student.fullName && this.student.email) ? 'view' : 'fill';
      },
      error: () => {
        this.student = { ...this.student };
        this.mode = 'fill';
      }
    });
  }

  updateProfile() {
    this.success = '';
    this.error = '';
    this.api.updateProfile(this.student).subscribe({
      next: () => {
        this.success = 'Profile updated successfully!';
        this.loadProfile();
      },
      error: () => this.error = 'Update failed, please try again.'
    });
  }

  editProfile() {
    this.mode = 'edit';
  }

  cancelEdit() {
    this.mode = 'view';
  }

  onFileChange(event: any) {
    const file = event.target.files[0];
    if (file) {
      const formData = new FormData();
      formData.append('file', file);
      this.api.uploadResume(formData).subscribe({
        next: (res: any) => {
          this.student.resumePath = res.path;
          this.success = 'Resume uploaded!';
        },
        error: () => this.error = 'Resume upload failed.'
      });
    }
  }

  onProfilePicChange(event: any) {
    const file = event.target.files[0];
    if (file) {
      const formData = new FormData();
      formData.append('file', file);
      this.api.uploadProfilePic(formData).subscribe({  // <-- make sure API has uploadProfilePic
        next: (res: any) => {
          this.student.profilePicPath = res.path;
          this.success = 'Profile picture uploaded!';
        },
        error: () => this.error = 'Profile picture upload failed.'
      });
    }
  }
}

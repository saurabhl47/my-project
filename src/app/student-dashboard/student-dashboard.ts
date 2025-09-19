import { Component } from '@angular/core';
import { Api } from '../api';
import { CommonModule } from '@angular/common';
import { NavbarStudentComponent } from '../navbar-student/navbar-student';
import { RouterModule, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-student-dashboard',
  templateUrl: './student-dashboard.html',
  styleUrls: ['./student-dashboard.css'],
  standalone: true,
  imports: [CommonModule,RouterModule,          // <-- needed for routerLink & router-outlet
    RouterOutlet,NavbarStudentComponent]
})
export class StudentDashboard {
  username = '';
  constructor(private api: Api) {
    this.api.getMe().subscribe({
      next: (me: any) => this.username = me.username
    });
  }
}

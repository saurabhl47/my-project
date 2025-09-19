import { Routes } from '@angular/router';
import { Home } from './home/home'; // login/register
import { Register } from './register/register';
import { StudentDashboard } from './student-dashboard/student-dashboard';
import { StudentProfile } from './student-profile/student-profile';
import { Drives } from './drives/drives';
import { AdminApplications } from './admin-applications/admin-applications';
import { AuthComponent } from './auth/auth';
import { AuthGuard } from './auth-guard/auth-guard';
import { AdminDashboard } from './admin-dashboard/admin-dashboard';
import { AdminDrives } from './admin-drives/admin-drives';
import { AdminAddDrive } from './admin-add-drives/admin-add-drives';
import { AdminProfilePage } from './admin-profile-page/admin-profile-page';
import { AdminProfile } from './admin-profile/admin-profile';
import { AdminUsers } from './admin-users/admin-users';
import { AdminDriveDetails } from './admin-drive-details/admin-drive-details';
import { SkillsComponent } from './skills/skills';

export const routes: Routes = [
  // Admin routes with AuthGuard
  {
    path: 'admin',
    canActivate: [AuthGuard],
    children: [
      { path: 'dashboard', component: AdminDashboard },
      { path: 'drives', component: AdminDrives },
      { path: 'drives/add', component: AdminAddDrive },
      { path: 'drives/:id', component: AdminDriveDetails },
      { path: 'profile', component: AdminProfilePage },
      { path: 'applications', component: AdminApplications },
      { path: 'users', component: AdminUsers },
      { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
    ]
  },

  // Public routes (home/login/register)
  { path: '', component: Home },
  { path: 'login', component: AuthComponent },
  { path: 'register', component: AuthComponent },

  // Student routes
  { path: 'dashboard', component: StudentDashboard },
  { path: 'profile', component: StudentProfile },
  { path: 'drives', component: Drives },
  { path: 'skills', component: SkillsComponent },   // ✅ FIX: Added skills here for student

  // Catch-all redirect
  { path: '**', redirectTo: '' }
];

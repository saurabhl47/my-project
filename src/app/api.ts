import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

// Define Skill interface here so Api knows about it
export interface Skill {
  name: string;
  rating: number; // 1–5
}

@Injectable({ providedIn: 'root' })
export class Api {
  baseUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  register(data: any) {
    return this.http.post(this.baseUrl + '/auth/register', data, { withCredentials: true });
  }

  login(data: any) {
    return this.http.post(this.baseUrl + '/auth/login', data, { withCredentials: true });
  }

  logout() {
    return this.http.post(this.baseUrl + '/auth/logout', {}, { withCredentials: true });
  }

  getMe() {
    return this.http.get(this.baseUrl + '/auth/me', { withCredentials: true });
  }

  getProfile() {
    return this.http.get(this.baseUrl + '/student/profile', { withCredentials: true });
  }

  updateProfile(data: any) {
    return this.http.put(this.baseUrl + '/student/profile', data, { withCredentials: true });
  }

  uploadResume(data: FormData) {
    return this.http.post(this.baseUrl + '/student/profile/resume', data, { withCredentials: true });
  }

  getDrives() {
    return this.http.get<any[]>(this.baseUrl + '/drives', { withCredentials: true });
  }

  applyToDrive(driveId: number) {
    return this.http.post(this.baseUrl + `/drives/${driveId}/apply`, {}, { withCredentials: true });
  }

  getStudentApplications() {
    return this.http.get<any[]>(this.baseUrl + '/student/applications', { withCredentials: true });
  }

  getApplications() {
    return this.http.get<any[]>(this.baseUrl + '/admin/applications', { withCredentials: true });
  }

  getUsers() {
    return this.http.get<any[]>(this.baseUrl + '/admin/users', { withCredentials: true });
  }

  deleteUser(id: number) {
    return this.http.delete(`${this.baseUrl}/admin/users/${id}`, { withCredentials: true });
  }

  createDrive(data: any) {
    return this.http.post(this.baseUrl + '/drives', data, { withCredentials: true });
  }

  getApplicationsForDrive(driveId: number) {
    return this.http.get<any[]>(this.baseUrl + `/admin/drives/${driveId}/applications`, { withCredentials: true });
  }

  updateApplicationStatus(applicationId: number, status: string) {
    return this.http.put(this.baseUrl + `/admin/applications/${applicationId}/status`, { status }, { withCredentials: true });
  }

  getAdminProfile() {
    return this.http.get(this.baseUrl + '/admin/profile', { withCredentials: true });
  }

  updateAdminProfile(data: any) {
    return this.http.put(this.baseUrl + '/admin/profile', data, { withCredentials: true });
  }

  getCompanyApplicationStats() {
    return this.http.get<any[]>(this.baseUrl + '/admin/company-application-stats', { withCredentials: true });
  }

  uploadProfilePic(formData: FormData) {
    return this.http.post<{ path: string }>(this.baseUrl + '/student/upload-profile-pic', formData, { withCredentials: true });
  }

  // ---- Skills API ----
  getSkills(): Observable<Skill[]> {
  return this.http.get<Skill[]>(this.baseUrl + '/student/skills', { withCredentials: true });
}

addSkill(skill: Skill): Observable<Skill> {
  return this.http.post<Skill>(this.baseUrl + '/student/skills', skill, { withCredentials: true });
}


  deleteSkill(skillName: string): Observable<any> {
    return this.http.delete(this.baseUrl + `/skills/${encodeURIComponent(skillName)}`, { withCredentials: true });
  }
}

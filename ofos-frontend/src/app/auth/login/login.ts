import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgIf } from '@angular/common';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, NgIf],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  email = '';
  password = '';
  loading = false;
  errorMessage = '';

  constructor(private auth: AuthService, private router: Router) {}

  submitLogin() {
    this.loading = true;
    this.errorMessage = '';
    this.auth.login(this.email, this.password).subscribe({
      next: (token) => {
        console.log('LOGIN TOKEN:', token);
        this.loading = false;
        const role = localStorage.getItem('role') || '';
        if (role === 'ADMIN') this.router.navigate(['/admin/dashboard']);
        else if (role === 'DELIVERY') this.router.navigate(['/delivery/dashboard']);
        else this.router.navigate(['/customer/dashboard']);
      },
      error: (err) => {
        console.error('login error', err);
        this.loading = false;
        this.errorMessage = 'Invalid credentials or server error';
      }
    });
  }
}
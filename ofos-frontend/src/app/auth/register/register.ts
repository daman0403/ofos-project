import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgIf } from '@angular/common';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule, NgIf],
  templateUrl: './register.html',
  styleUrl: './register.css'
})
export class Register {
  name = '';
  email = '';
  password = '';
  loading = false;
  message = '';

  constructor(private auth: AuthService, private router: Router) {}

  submitRegister() {
    this.loading = true;
    this.auth.register(this.name, this.email, this.password).subscribe({
      next: () => {
        this.loading = false;
        this.message = 'Registered successfully — please login.';
        setTimeout(()=> this.router.navigate(['/login']), 1200);
      },
      error: (e) => {
        console.error(e);
        this.loading = false;
        this.message = 'Registration failed';
      }
    });
  }
}
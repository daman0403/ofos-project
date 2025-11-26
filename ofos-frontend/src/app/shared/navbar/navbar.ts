import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './navbar.html',
  styleUrl: './navbar.css'
})
export class Navbar {
  constructor(private auth: AuthService) {}
  isLogged() { return this.auth.isLoggedIn(); }
  logout() { this.auth.logout(); window.location.href = '/login'; }
}
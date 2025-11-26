import { Component } from '@angular/core';
import { CommonModule, NgIf } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule, NgIf, FormsModule],
  templateUrl: './profile.html',
  styleUrl: './profile.css'
})
export class Profile {
  user:any = {};
  loading=true;
  private API = 'http://localhost:8080/api/profile';

  constructor(private http: HttpClient) {
    this.http.get(this.API + '/me').subscribe({
      next: (u:any)=> { this.user = u; this.loading=false; },
      error: ()=> this.loading=false
    });
  }

  save() {
    this.http.put(this.API + '/me', this.user).subscribe(()=> alert('Saved'));
  }
}
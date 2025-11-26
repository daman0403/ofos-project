import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { tap } from 'rxjs/operators';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private BASE = 'http://localhost:8080/auth';

  constructor(private http: HttpClient) {}

  // backend returns raw token string. use responseType:'text'
  login(email: string, password: string): Observable<string> {
    return this.http.post(`${this.BASE}/login`, { email, password }, { responseType: 'text' })
      .pipe(
        tap(token => {
          if (token) {
            localStorage.setItem('token', token);
            // try to parse role from token payload
            try {
              const payload = JSON.parse(atob(token.split('.')[1]));
              if (payload?.role) localStorage.setItem('role', payload.role);
            } catch(e) { /* ignore */ }
          }
        })
      );
  }

  register(name: string, email: string, password: string) {
    return this.http.post(`${this.BASE}/register`, { name, email, password });
  }

  getToken(): string | null { return localStorage.getItem('token'); }
  getRole(): string | null { return localStorage.getItem('role'); }
  isLoggedIn(): boolean { return !!this.getToken(); }
  logout() { localStorage.removeItem('token'); localStorage.removeItem('role'); }
}
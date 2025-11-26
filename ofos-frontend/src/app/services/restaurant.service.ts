import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Restaurant } from '../models/restaurant';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class RestaurantService {
  private BASE = 'http://localhost:8080/api/restaurants';

  constructor(private http: HttpClient) {}

  list(): Observable<Restaurant[]> {
    return this.http.get<Restaurant[]>(this.BASE);
  }

  get(id: number): Observable<Restaurant> {
    return this.http.get<Restaurant>(`${this.BASE}/${id}`);
  }

  // admin operations
  create(payload: Partial<Restaurant>): Observable<Restaurant> {
    return this.http.post<Restaurant>(this.BASE, payload);
  }

  update(id: number, payload: Partial<Restaurant>): Observable<Restaurant> {
    return this.http.put<Restaurant>(`${this.BASE}/${id}`, payload);
  }

  delete(id: number): Observable<any> {
    return this.http.delete(`${this.BASE}/${id}`);
  }
}

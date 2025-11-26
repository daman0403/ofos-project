import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { MenuItem } from '../models/menu-item';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class MenuService {
  private REST = 'http://localhost:8080/api/restaurants';
  private ITEM = 'http://localhost:8080/api/items';

  constructor(private http: HttpClient) {}

  listByRestaurant(restaurantId: number): Observable<MenuItem[]> {
    return this.http.get<MenuItem[]>(`${this.REST}/${restaurantId}/items`);
  }

  get(itemId: number): Observable<MenuItem> {
    return this.http.get<MenuItem>(`${this.ITEM}/${itemId}`);
  }

  // admin
  create(restaurantId: number, payload: Partial<MenuItem>): Observable<MenuItem> {
    return this.http.post<MenuItem>(`${this.REST}/${restaurantId}/items`, payload);
  }

  update(itemId: number, payload: Partial<MenuItem>): Observable<MenuItem> {
    return this.http.put<MenuItem>(`${this.ITEM}/${itemId}`, payload);
  }

  delete(itemId: number): Observable<any> {
    return this.http.delete(`${this.ITEM}/${itemId}`);
  }
}
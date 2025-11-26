import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';
import { CartItem } from '../models/cart-item';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class CartService {
  private API = 'http://localhost:8080/api/cart';
  private items$ = new BehaviorSubject<CartItem[]>([]);

  constructor(private http: HttpClient) {
    // try load server cart on startup
    this.refreshFromServer();
  }

  getItemsObservable() {
    return this.items$.asObservable();
  }

  refreshFromServer() {
    this.http.get<CartItem[]>(this.API).subscribe({
      next: items => this.items$.next(items || []),
      error: () => {} // ignore
    });
  }

  addToCart(foodId: number, qty = 1) {
    return this.http.post<CartItem>(`${this.API}/add`, { foodId, quantity: qty })
      .subscribe(() => this.refreshFromServer());
  }

  updateItem(id: number, quantity: number) {
    return this.http.put(`${this.API}/update`, { id, quantity })
      .subscribe(() => this.refreshFromServer());
  }

  removeItem(id: number) {
    return this.http.delete(`${this.API}/${id}`)
      .subscribe(() => this.refreshFromServer());
  }

  clearLocal() {
    this.items$.next([]);
  }
}
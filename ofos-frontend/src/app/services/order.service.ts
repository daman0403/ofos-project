import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Order } from '../models/order';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class OrderService {
  private API = 'http://localhost:8080/api/order';

  constructor(private http: HttpClient) {}

  placeOrder(): Observable<Order> {
    return this.http.post<Order>(`${this.API}/place`, {});
  }

  myOrders(): Observable<Order[]> {
    return this.http.get<Order[]>(`${this.API}/my-orders`);
  }

  allOrders(): Observable<Order[]> {
    return this.http.get<Order[]>(`${this.API}/all`);
  }

  updateStatus(id: number, status: string): Observable<Order> {
    return this.http.put<Order>(`${this.API}/${id}/status`, null, { params: { status } });
  }

  getOrder(id: number): Observable<Order> {
    return this.http.get<Order>(`${this.API}/${id}`);
  }
}
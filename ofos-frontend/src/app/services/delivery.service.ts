import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Order } from '../models/order';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class DeliveryService {
  private API = 'http://localhost:8080/api/delivery';

  constructor(private http: HttpClient) {}

  // get orders assigned to current delivery agent
  myAssignedOrders(): Observable<Order[]> {
    return this.http.get<Order[]>(`${this.API}/my-orders`);
  }

  // update status
  updateStatus(orderId: number, status: string): Observable<Order> {
    return this.http.put<Order>(`${this.API}/orders/${orderId}/status`, null, { params: { status } });
  }
}
import { Component } from '@angular/core';
import { CommonModule, NgFor, NgIf } from '@angular/common';
import { OrderService } from '../../services/order.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-orders',
  standalone: true,
  imports: [CommonModule, NgFor, NgIf],
  templateUrl: './orders.html'
})
export class Orders {
  orders: any[] = [];
  loading = true;

  constructor(private order: OrderService, private router: Router) {
    this.order.myOrders().subscribe({
      next: (list:any) => { this.orders = list || []; this.loading = false; },
      error: () => this.loading = false
    });
  }

  track(id:number) {
    this.router.navigate(['/customer/track', id]);
  }
}
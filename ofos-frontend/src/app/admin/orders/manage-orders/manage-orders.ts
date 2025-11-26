import { Component } from '@angular/core';
import { CommonModule, NgFor, NgIf } from '@angular/common';
import { OrderService } from '../../../services/order.service';

@Component({
  selector: 'app-manage-orders',
  standalone: true,
  imports: [CommonModule, NgFor, NgIf],
  templateUrl: './manage-orders.html',
  styleUrl: './manage-orders.css'
})
export class ManageOrders {
  orders: any[] = [];
  loading = true;

  constructor(private order: OrderService) {
    this.load();
  }

  load() {
    this.loading = true;
    this.order.allOrders().subscribe({
      next: list => { this.orders = list; this.loading = false; },
      error: () => this.loading = false
    });
  }

  updateStatus(o:any, status:string) {
    this.order.updateStatus(o.id, status).subscribe({
      next: () => this.load()
    });
  }
}
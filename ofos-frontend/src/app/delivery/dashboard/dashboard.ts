import { Component } from '@angular/core';
import { CommonModule, NgFor, NgIf } from '@angular/common';
import { DeliveryService } from '../../services/delivery.service';

@Component({
  selector: 'app-delivery-dashboard',
  standalone: true,
  imports: [CommonModule, NgFor, NgIf],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css'
})
export class Dashboard {
  orders: any[] = [];
  loading = true;

  constructor(private ds: DeliveryService) {
    this.load();
  }

  load() {
    this.loading = true;
    this.ds.myAssignedOrders().subscribe({
      next: list => { this.orders = list; this.loading = false; },
      error: ()=> this.loading = false
    });
  }

  markOutForDelivery(o:any) {
    this.ds.updateStatus(o.id, 'OUT_FOR_DELIVERY').subscribe(()=> this.load());
  }

  markDelivered(o:any) {
    this.ds.updateStatus(o.id, 'DELIVERED').subscribe(()=> this.load());
  }
}
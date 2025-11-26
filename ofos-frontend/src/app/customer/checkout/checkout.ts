import { Component } from '@angular/core';
import { CommonModule, NgIf } from '@angular/common';
import { OrderService } from '../../services/order.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-checkout',
  standalone: true,
  imports: [CommonModule, NgIf],
  templateUrl: './checkout.html',
  styleUrl: './checkout.css'
})
export class Checkout {
  loading = false;
  message = '';

  constructor(private order: OrderService, private router: Router) {}

  place() {
    this.loading = true;
    this.order.placeOrder().subscribe({
      next: (o) => {
        this.loading = false;
        this.message = 'Order placed!';
        setTimeout(()=> this.router.navigate(['/customer/orders']), 800);
      },
      error: (e) => { this.loading = false; this.message = 'Failed to place order'; }
    });
  }
}
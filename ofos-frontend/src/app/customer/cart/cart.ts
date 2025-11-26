import { Component } from '@angular/core';
import { CommonModule, NgFor, NgIf } from '@angular/common';
import { CartService } from '../../services/cart.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [CommonModule, NgFor, NgIf],
  templateUrl: './cart.html',
  styleUrl: './cart.css'
})
export class CartPage {
  items: any[] = [];
  loading = true;

  constructor(private cart: CartService, private router: Router) {
    this.cart.getItemsObservable().subscribe(list => {
      this.items = list || [];
      this.loading = false;
    });
  }

  inc(item: any) {
    this.cart.updateItem(item.id, item.quantity + 1);
  }

  dec(item: any) {
    if (item.quantity > 1) this.cart.updateItem(item.id, item.quantity - 1);
    else this.cart.removeItem(item.id);
  }

  remove(item:any) {
    this.cart.removeItem(item.id);
  }

  checkout() {
    this.router.navigate(['/customer/checkout']);
  }

  total() {
    return this.items.reduce((s, it) => s + (it.food.price * it.quantity), 0);
  }
}
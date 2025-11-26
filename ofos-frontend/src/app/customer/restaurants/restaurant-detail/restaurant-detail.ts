import { Component } from '@angular/core';
import { CommonModule, NgFor, NgIf } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { MenuService } from '../../../services/menu.service';
import { MenuItem } from '../../../models/menu-item';
import { CartService } from '../../../services/cart.service';

@Component({
  selector: 'app-restaurant-detail',
  standalone: true,
  imports: [CommonModule, NgFor, NgIf],
  templateUrl: './restaurant-detail.html',
  styleUrl: './restaurant-detail.css'
})
export class RestaurantDetail {
  items: MenuItem[] = [];
  loading = true;
  restaurantId!: number;

  constructor(
    private route: ActivatedRoute,
    private menu: MenuService,
    private cart: CartService
  ) {
    this.route.params.subscribe(params => {
      this.restaurantId = +params['id'];
      this.load();
    });
  }

  load() {
    this.loading = true;
    this.menu.listByRestaurant(this.restaurantId).subscribe({
      next: data => { this.items = data; this.loading = false; },
      error: () => { this.loading = false; }
    });
  }

  add(item: MenuItem) {
    this.cart.addToCart(item.id, 1);
    alert('Added to cart');
  }
}
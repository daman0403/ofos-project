import { Component } from '@angular/core';
import { CommonModule, NgFor } from '@angular/common';
import { RouterLink } from '@angular/router';
import { RestaurantService } from '../../../services/restaurant.service';
import { Restaurant } from '../../../models/restaurant';

@Component({
  selector: 'app-restaurant-list',
  standalone: true,
  imports: [CommonModule, NgFor, RouterLink],
  templateUrl: './restaurant-list.html',
  styleUrl: './restaurant-list.css'
})
export class RestaurantList {
  restaurants: Restaurant[] = [];
  loading = true;
  constructor(private rs: RestaurantService) {
    this.rs.list().subscribe({
      next: data => { this.restaurants = data; this.loading = false; },
      error: () => { this.loading = false; }
    });
  }
}
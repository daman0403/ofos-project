import { Component } from '@angular/core';
import { CommonModule, NgFor, NgIf } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RestaurantService } from '../../../services/restaurant.service';
import { Restaurant } from '../../../models/restaurant';

@Component({
  selector: 'app-manage-restaurants',
  standalone: true,
  imports: [CommonModule, NgFor, NgIf, FormsModule],
  templateUrl: './manage-restaurants.html',
  styleUrl: './manage-restaurants.css'
})
export class ManageRestaurants {
  list: Restaurant[] = [];
  loading = true;

  // form model
  editing: Partial<Restaurant> | null = null;

  constructor(private rs: RestaurantService) {
    this.load();
  }

  load() {
    this.loading = true;
    this.rs.list().subscribe({
      next: data => { this.list = data; this.loading = false; },
      error: () => this.loading = false
    });
  }

  startCreate() {
    this.editing = { name: '', address: '', cuisine: '', image: '' };
  }

  startEdit(r: Restaurant) {
    this.editing = { ...r };
  }

  cancel() {
    this.editing = null;
  }

  save() {
    if (!this.editing) return;
    const id = (this.editing as any).id;
    if (id) {
      this.rs.update(id, this.editing as Restaurant).subscribe({
        next: () => { this.editing = null; this.load(); }
      });
    } else {
      this.rs.create(this.editing as Restaurant).subscribe({
        next: () => { this.editing = null; this.load(); }
      });
    }
  }

  remove(id: number) {
    if (!confirm('Delete restaurant?')) return;
    this.rs.delete(id).subscribe({
      next: () => this.load()
    });
  }
}
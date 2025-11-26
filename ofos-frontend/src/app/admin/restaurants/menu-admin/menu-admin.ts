import { Component } from '@angular/core';
import { CommonModule, NgFor, NgIf } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MenuService } from '../../../services/menu.service';
import { RestaurantService } from '../../../services/restaurant.service';

@Component({
  selector: 'app-menu-admin',
  standalone: true,
  imports: [CommonModule, NgFor, NgIf, FormsModule],
  templateUrl: './menu-admin.html',
  styleUrl: './menu-admin.css'
})
export class MenuAdmin {
  restaurants: any[] = [];
  items: any[] = [];
  selectedRestaurant = 0;
  loading = false;
  editing: any = null;

  constructor(private menu: MenuService, private rs: RestaurantService) {
    this.rs.list().subscribe(r => this.restaurants = r);
  }

  onRestaurantChange() {
    if (!this.selectedRestaurant) return;
    this.load();
  }

  load() {
    this.loading = true;
    this.menu.listByRestaurant(this.selectedRestaurant).subscribe({
      next: data => { this.items = data; this.loading = false; },
      error: () => this.loading = false
    });
  }

  startCreate() { this.editing = { name:'', description:'', price:0, veg:false, image:'' }; }
  startEdit(it:any) { this.editing = { ...it }; }
  cancel() { this.editing = null; }

  save() {
    if (!this.editing) return;
    if (this.editing.id) {
      this.menu.update(this.editing.id, this.editing).subscribe(()=> this.load());
    } else {
      this.menu.create(this.selectedRestaurant, this.editing).subscribe(()=> this.load());
    }
    this.editing = null;
  }

  remove(id:number) {
    if (!confirm('Delete item?')) return;
    this.menu.delete(id).subscribe(()=> this.load());
  }
}
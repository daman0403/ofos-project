import { Component } from '@angular/core';
import { CommonModule, NgFor, NgIf } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-address',
  standalone: true,
  imports: [CommonModule, NgFor, NgIf, FormsModule],
  templateUrl: './address.html',
  styleUrl: './address.css'
})
export class AddressComponent {
  addresses: any[] = [];
  loading=true;
  api = 'http://localhost:8080/api/address';

  model: any = null;

  constructor(private http: HttpClient) { this.load(); }

  load() {
    this.http.get<any[]>(this.api).subscribe({
      next: d => { this.addresses = d; this.loading=false; },
      error: ()=> this.loading=false
    });
  }

  startCreate() { this.model = { line1:'', city:'', zipcode:'' }; }
  edit(a:any) { this.model = { ...a }; }
  cancel() { this.model = null; }
  save() {
    if (this.model.id) {
      this.http.put(`${this.api}/${this.model.id}`, this.model).subscribe(()=> { this.model=null; this.load(); });
    } else {
      this.http.post(this.api, this.model).subscribe(()=> { this.model=null; this.load(); });
    }
  }
  remove(id:number) {
    if (!confirm('Delete?')) return;
    this.http.delete(`${this.api}/${id}`).subscribe(()=> this.load());
  }
}
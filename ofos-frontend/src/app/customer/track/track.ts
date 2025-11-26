import { Component } from '@angular/core';
import { CommonModule, NgIf } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { OrderService } from '../../services/order.service';

@Component({
  selector: 'app-order-track',
  standalone: true,
  imports: [CommonModule, NgIf],
  templateUrl: './track.html'
})
export class OrderTrack {
  order:any;
  loading=true;

  constructor(private route: ActivatedRoute, private orderSvc: OrderService){
    this.route.params.subscribe(p => {
      const id = +p['id'];
      this.orderSvc.getOrder(id).subscribe({
        next: o => { this.order = o; this.loading=false; },
        error: ()=> this.loading=false
      });
    });
  }
}

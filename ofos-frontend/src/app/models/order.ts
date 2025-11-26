import { CartItem } from './cart-item';

export type OrderStatus = 'PENDING' | 'OUT_FOR_DELIVERY' | 'DELIVERED';

export interface Order {
  id?: number;
  user?: any;
  items: Array<{ food: any; quantity: number; price: number }>;
  totalAmount: number;
  status?: OrderStatus;
  createdAt?: string;
}

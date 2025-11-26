import { MenuItem } from './menu-item';

export interface CartItem {
  id?: number;
  food: MenuItem;
  quantity: number;
}
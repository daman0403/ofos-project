import { Restaurant } from './restaurant';

export interface MenuItem {
  id: number;
  name: string;
  description?: string;
  price: number;
  image?: string;
  veg?: boolean;
  restaurant?: Restaurant;
}
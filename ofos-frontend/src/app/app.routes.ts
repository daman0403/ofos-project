import { Routes } from '@angular/router';

// auth
import { Login } from './auth/login/login';
import { Register } from './auth/register/register';

// admin
import { Dashboard as AdminDashboard } from './admin/dashboard/dashboard';
import { ManageRestaurants } from './admin/restaurants/manage-restaurants/manage-restaurants';
import { ManageOrders } from './admin/orders/manage-orders/manage-orders';

// customer
import { Dashboard as CustomerDashboard } from './customer/dashboard/dashboard';

// delivery
import { Dashboard as DeliveryDashboard } from './delivery/dashboard/dashboard';
import { RestaurantList } from './customer/restaurants/restaurant-list/restaurant-list';
import { RestaurantDetail } from './customer/restaurants/restaurant-detail/restaurant-detail';
import { CartPage } from './customer/cart/cart';
import { Checkout } from './customer/checkout/checkout';
import { Orders } from './customer/orders/orders';
import { OrderTrack } from './customer/track/track';


import { MenuAdmin } from './admin/restaurants/menu-admin/menu-admin';
import { Profile } from './profile/profile.component';
import { AddressComponent } from './profile/address.component';



export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },

  { path: 'login', component: Login },
  { path: 'register', component: Register },

  { path: 'admin/dashboard', component: AdminDashboard },
  { path: 'admin/restaurants', component: ManageRestaurants },
  { path: 'admin/orders', component: ManageOrders },

  { path: 'customer/dashboard', component: CustomerDashboard },

  { path: 'delivery/dashboard', component: DeliveryDashboard },

  { path: '**', redirectTo: 'login' },

  { path: 'customer/restaurants', component: RestaurantList },
  { path: 'customer/restaurants/:id', component: RestaurantDetail },
  { path: 'customer/cart', component: CartPage },
  { path: 'customer/checkout', component: Checkout },
  { path: 'customer/orders', component: Orders },
  { path: 'customer/track/:id', component: OrderTrack },

  // admin
  { path: 'admin/restaurants', component: ManageRestaurants },
  { path: 'admin/restaurants/:id/menu', component: MenuAdmin }, // (optional)
  { path: 'admin/orders', component: ManageOrders },

  // profile/address
  { path: 'profile', component: Profile },
  { path: 'profile/addresses', component: AddressComponent },

  // delivery
  { path: 'delivery/dashboard', component: DeliveryDashboard },
];
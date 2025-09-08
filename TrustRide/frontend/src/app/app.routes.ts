import { Routes } from '@angular/router';
import { Home } from './home/home';
import { Login } from './login/login';
import { AppUsers } from './app-users/app-users';
import { Addresses } from './addresses/addresses';
import { RideGroups } from './ride-groups/ride-groups';
import { RidesRoutes } from './rides-routes/rides-routes';
import { RouteSchedules } from './route-schedules/route-schedules';
import { Reservations } from './reservations/reservations';
import { Validations } from './validations/validations';

export const routes: Routes = [
  { path: '', component: Home },
  { path: 'login', component: Login },
  { path: 'app-users', component: AppUsers },
  { path: 'addresses', component: Addresses },
  { path: 'ride-groups', component: RideGroups },
  { path: 'rides-routes', component: RidesRoutes },
  { path: 'route-schedules', component: RouteSchedules },
  { path: 'reservations', component: Reservations },
  { path: 'validations', component: Validations }
];

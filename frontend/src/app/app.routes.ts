import { Routes } from '@angular/router';
import { UsersListComponent } from './users-list/users-list.component';
import { RegisterComponent } from './register/register.component';



export const routes: Routes = [
  {
    path:"",
    component:RegisterComponent
  },
  {
    path:"signup",
    component:RegisterComponent
  },
  {
    path:"users",
    component:UsersListComponent
  }
];

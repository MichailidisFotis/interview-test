import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { User } from '../models/User.model';
import { UsersService } from '../services/users.service';

@Component({
  selector: 'app-users-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './users-list.component.html',
  styleUrl: './users-list.component.css'
})
export class UsersListComponent implements OnInit {

  // users: User[] = [];

  users = signal<User[] | undefined>(undefined);

  selectedUserHomeAddresses:any[] = []
  selectedUser?: User;

  constructor(private userService: UsersService) {}

  ngOnInit(): void {
    

    this.userService.getAll().subscribe({

      next:((response)=>{

        this.users.set(response?.body.data)

        

        console.log(this.users)
        
      })

    })
  }

  showDetails(user: User) {

    this.userService.getById(user.id).subscribe({
      next:(response)=>{

        
        this.selectedUser = response.body.data;

        console.log(this.selectedUser)



        if(this.selectedUser?.homeAddresses)
          this.selectedUserHomeAddresses.push(...this.selectedUser.homeAddresses)




      }
    });




    console.log(this.selectedUser)
  }

  closePopup() {
    this.selectedUser = undefined;
  }

  deleteUser(user: User) {

     console.log(user)

    if (confirm(`Delete ${user.name} ${user.surname}?`)) {
      // this.userService.deleteUser(user.id);
      // this.users = this.userService.getUsers();

      this.userService.delete(user.id).subscribe({
        next:(response=>{

        var updated_users =  this.users()?.filter((u)=>u.id !== user.id);

        this.users.set(updated_users);



        })
      })

      this.closePopup();
    }
  }


}

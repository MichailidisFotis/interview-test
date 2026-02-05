import { Component, OnInit } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { MessagesModule } from 'primeng/messages';
import { WorkAddressesService } from '../services/workAddresses.service';
import { HomeAddressesService } from '../services/homeAddresses.service';
import { UsersService } from '../services/users.service';
import { HomeAddress } from '../models/HomeAddress.model';
import { WorkAddress } from '../models/WorkAddress.model';
import { firstValueFrom } from 'rxjs';
// import { User } from '../models/User.model';


interface UserBody {
  id: string;
  name: string;
  surname: string;
  gender: string;
  birthdate: string;
  homeAddresses?: string[];
  workAddresses?: string[];

}


@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  standalone: true,
  styleUrl: './register.component.css',
  imports: [CommonModule, FormsModule, MessagesModule],
})
export class RegisterComponent {


  showAddresses = false;

  error!: boolean;
  errMessage!: string;

  successful = false;
  successMessage: string | undefined;

  model = {
    name: '',
    surname: '',
    gender: '',
    birthdate: '',

    homeAddresses: [] as HomeAddress[],
    workAddresses: [] as WorkAddress[]
  };


  constructor(private userService: UsersService,
    private workAddressesService: WorkAddressesService,
    private homeAddressesService: HomeAddressesService
  ) { }

  addHomeAddress() {
    this.model.homeAddresses.push({
      road: '',
      number: 0,
      city: ''
    });
  }

  removeHomeAddress(index: number) {
    this.model.homeAddresses.splice(index, 1);
  }


  addWorkAddress() {
    this.model.workAddresses.push({
      road: '',
      number: 0,
      city: ''
    });
  }

  removeWorkAddress(index: number) {
    this.model.workAddresses.splice(index, 1);
  }



  async createUser() {
    try {
      const homeResponse = await firstValueFrom(
        this.homeAddressesService.create(this.model.homeAddresses)
      );

      const workResponse = await firstValueFrom(
        this.workAddressesService.create(this.model.workAddresses)
      );

      const homeAddressesIds = homeResponse.body.data;
      const workAddressesIds = workResponse.body.data;

      const userBody: any = {
        name: this.model.name,
        surname: this.model.surname,
        birthdate: this.model.birthdate,
        gender: this.model.gender,
        homeAddresses: homeAddressesIds,
        workAddresses: workAddressesIds
      };

      const userResponse = await firstValueFrom(
        this.userService.create(userBody)
      );

      this.successful = true;
      this.error = false;
      this.successMessage = userResponse.body?.message;

    } catch (err) {
      this.successful = false;
      this.error = true;
      console.error(err);
    }
  }

  submit(form: any) {

    // let homeAddressesIds: string[] = [];
    // let workAddressesIds: string[] = [];
    // let userBody: UserBody = {
    //   name: "",
    //   id: '',
    //   surname: '',
    //   gender: '',
    //   birthdate: ''
    // }




    if (form.valid) {

      this.createUser();
    }
    else {
      this.successful = false;
      this.error = true;
      this.errMessage = "please add all required values"
    }

  }
}

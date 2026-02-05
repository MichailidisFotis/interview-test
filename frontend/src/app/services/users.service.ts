import { DestroyRef, inject, Injectable } from '@angular/core';

import { HttpClient, HttpErrorResponse } from '@angular/common/http';


import { catchError, map, Observable, throwError } from 'rxjs';
import { response } from 'express';
import { User } from '../models/User.model';



interface UserBody {
  id: string;
  name: string;
  surname: string;
  gender: string;
  birthdate: string;
  homeAddresses?:string[];
  workAddresses?:string[];

}

@Injectable({
    providedIn: 'root',
})
export class UsersService {
    private httpclient = inject(HttpClient);
    private destroyRef = inject(DestroyRef);


    getAll() {
        return this.httpclient.get<any>(
            'http://localhost:8080/users',
            {
                observe: 'response'
            }
        ).pipe(
            catchError((error: HttpErrorResponse) => {
                // Log the full error for debugging
                console.error('Backend Error:', error);

                // Extract backend error message
                let errorMessage = 'An unknown error occurred';
                if (error.error && error.error.message) {
                    errorMessage = error.error.message; // Use the backend message
                }


                return throwError(() => new Error(errorMessage));
            }));
    }



    getById(id:string) {
        return this.httpclient.get<any>(
            `http://localhost:8080/users/${id}`,
            {
                observe: 'response'
            }
        ).pipe(
            catchError((error: HttpErrorResponse) => {
                // Log the full error for debugging
                console.error('Backend Error:', error);

                // Extract backend error message
                let errorMessage = 'An unknown error occurred';
                if (error.error && error.error.message) {
                    errorMessage = error.error.message; // Use the backend message
                }


                return throwError(() => new Error(errorMessage));
            }));
    }

    delete(id:string){
     return this.httpclient.delete<any>(
            `http://localhost:8080/users/${id}`,
            {
                observe: 'response'
            }
        ).pipe(
            catchError((error: HttpErrorResponse) => {
                // Log the full error for debugging
                console.error('Backend Error:', error);

                // Extract backend error message
                let errorMessage = 'An unknown error occurred';
                if (error.error && error.error.message) {
                    errorMessage = error.error.message; // Use the backend message
                }


                return throwError(() => new Error(errorMessage));
            }));
    }


    create(body:UserBody){
                return this.httpclient.post<any>(
            `http://localhost:8080/users`,
            body,
            {
                observe: 'response'
            }
        ).pipe(
            catchError((error: HttpErrorResponse) => {
                // Log the full error for debugging
                console.error('Backend Error:', error);

                // Extract backend error message
                let errorMessage = 'An unknown error occurred';
                if (error.error && error.error.message) {
                    errorMessage = error.error.message; // Use the backend message
                }


                return throwError(() => new Error(errorMessage));
            }));
    }


}


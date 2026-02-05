import { DestroyRef, inject, Injectable } from '@angular/core';

import { HttpClient, HttpErrorResponse } from '@angular/common/http';


import { catchError, map, Observable, throwError } from 'rxjs';
import { response } from 'express';
import { WorkAddress } from '../models/WorkAddress.model';

@Injectable({
    providedIn: 'root',
})
export class WorkAddressesService {
    private httpclient = inject(HttpClient);
    private destroyRef = inject(DestroyRef);

    create(body:WorkAddress[]){
        return this.httpclient.post<any>(
            'http://localhost:8080/work-addresses',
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


import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Order } from '../models/models';

@Injectable({
    providedIn: 'root'
})
export class OrderService {
    private apiUrl = 'http://localhost:8888/api/commande';

    constructor(private http: HttpClient) { }

    createOrder(order: any): Observable<any> {
        // Adapter selon l'API de commande
        return this.http.post(this.apiUrl, order, { responseType: 'text' });
    }
}

import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class DataService {
  private baseUrl = 'https://cloud-leaf.senior.com.br/t/senior.com.br/bridge/1.0/rest/my_domain/my_service/entities';

  constructor(private http: HttpClient) {}

  private getHeaders(): HttpHeaders {
    const token = localStorage.getItem('access_token') || '';
    return new HttpHeaders({
      'Authorization': `Bearer ${token}`,
      'Content-Type': 'application/json'
    });
  }

  getAll(entity: string): Observable<any> {
    return this.http.get(`${this.baseUrl}/${entity}`, { headers: this.getHeaders() });
  }

  getById(entity: string, id: string): Observable<any> {
    return this.http.get(`${this.baseUrl}/${entity}/${id}`, { headers: this.getHeaders() });
  }
}

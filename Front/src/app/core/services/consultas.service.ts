import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../enviroments/enviroment';
import { Observable } from 'rxjs';
import { IdResponse } from '../models/common';

@Injectable({ providedIn: 'root' })
export class ConsultasService {
  private base = `${environment.apiUrl}/consultas`;
  constructor(private http: HttpClient) {}

  registrar(payload: { citaCodigo: string; diagnostico: string; tratamiento: string }): Observable<IdResponse> {
    return this.http.post<IdResponse>(this.base, payload);
  }
}

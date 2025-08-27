import { environment } from '../../../enviroments/enviroment';
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { Cita } from '../models/cita';

export interface CitaAgendarResponse {
  id: number;
  codigo: string;
}

@Injectable({ providedIn: 'root' })
export class CitasService {
  private base = `${environment.apiUrl}/citas`;

  constructor(private http: HttpClient) {}

  agendar(payload: Cita): Observable<CitaAgendarResponse> {
    return this.http.post<CitaAgendarResponse>(this.base, payload);
  }
}

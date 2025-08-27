import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../enviroments/enviroment';
import { Observable } from 'rxjs';
import { Medico } from '../models/medico';

@Injectable({ providedIn: 'root' })
export class MedicosService {
  private base = `${environment.apiUrl}/medicos`;

  constructor(private http: HttpClient) {}

  listar(): Observable<Medico[]> {
    return this.http.get<Medico[]>(this.base);
  }

  crear(payload: Medico): Observable<{ id: number }> {
    return this.http.post<{ id: number }>(this.base, payload);
  }

  getByDni(dni: string) {
    return this.http.get<Medico>(`${this.base}/dni/${dni}`);
  }
}


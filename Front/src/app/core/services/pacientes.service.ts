import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../enviroments/enviroment';
import { Observable } from 'rxjs';
import { Paciente } from '../models/paciente';

@Injectable({ providedIn: 'root' })
export class PacientesService {
  private base = `${environment.apiUrl}/pacientes`;

  constructor(private http: HttpClient) {}

  listar(): Observable<Paciente[]> {
    return this.http.get<Paciente[]>(this.base);
  }

  crear(payload: Paciente): Observable<{ id: number }> {
    return this.http.post<{ id: number }>(this.base, payload);
  }

  getByDni(dni: string): Observable<Paciente> {
    return this.http.get<Paciente>(`${this.base}/dni/${dni}`);
  }
}

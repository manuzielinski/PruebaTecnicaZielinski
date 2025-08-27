import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../enviroments/enviroment';
import { Observable } from 'rxjs';
import { HistorialPorPaciente, HistorialPorMedico } from '../models/historial';

@Injectable({ providedIn: 'root' })
export class HistorialService {
  private base = `${environment.apiUrl}/historial`;

  constructor(private http: HttpClient) {}

  porPacienteDni(dni: string): Observable<HistorialPorPaciente[]> {
    return this.http.get<HistorialPorPaciente[]>(`${this.base}/paciente`, { params: { dni } });
  }

  porMedicoDni(dni: string): Observable<HistorialPorMedico[]> {
    return this.http.get<HistorialPorMedico[]>(`${this.base}/medico`, { params: { dni } });
  }

  porPacienteNombre(nombre: string): Observable<HistorialPorPaciente[]> {
    return this.http.get<HistorialPorPaciente[]>(`${this.base}/paciente`, { params: { nombre } });
  }

  porMedicoNombre(nombre: string): Observable<HistorialPorMedico[]> {
    return this.http.get<HistorialPorMedico[]>(`${this.base}/medico`, { params: { nombre } });
  }
}

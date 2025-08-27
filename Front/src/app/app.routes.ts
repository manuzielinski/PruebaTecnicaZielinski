import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: 'medicos',    loadComponent: () => import('./features/medicos/medicos/medicos.component').then(m => m.MedicosComponent) },
  { path: 'pacientes',  loadComponent: () => import('./features/pacientes/pacientes/pacientes.component').then(m => m.PacientesComponent) },
  { path: 'citas',      loadComponent: () => import('./features/citas/cita-form/cita-form.component').then(m => m.CitaFormComponent) },
  { path: 'consultas',  loadComponent: () => import('./features/consultas/consulta-form/consulta-form.component').then(m => m.ConsultaFormComponent) },
  { path: 'historial',  loadComponent: () => import('./features/historial/historial/historial.component').then(m => m.HistorialComponent) },
  { path: '', redirectTo: 'medicos', pathMatch: 'full' },
  { path: '**', redirectTo: 'medicos' }
];

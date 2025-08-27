export type DateString = string;
export type TimeString = string;

export interface Cita {
  id?: number;
  fecha: string;
  hora: string;
  medicoDni: string;
  pacienteDni: string;
  codigo?: string;
}
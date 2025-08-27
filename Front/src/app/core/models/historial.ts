export interface HistorialBase {
  citaId: number;
  fecha: string;
  hora: string;
  diagnostico?: string | null;
  tratamiento?: string | null;
  creadoEn?: string | null;
}

export interface HistorialPorPaciente extends HistorialBase {
  medico: string;
  especialidad: string;
  medicoDni?: string;
  paciente?: string;
  pacienteDni?: string;
}

export interface HistorialPorMedico extends HistorialBase {
  paciente: string;
  pacienteDni?: string;
  medico?: string;
  medicoDni?: string;
}

export type HistorialRow = HistorialPorPaciente | HistorialPorMedico;

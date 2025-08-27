import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HistorialService } from '../../../core/services/historial.service';
import { HistorialPorPaciente, HistorialPorMedico } from '../../../core/models/historial';

@Component({
  selector: 'app-historial',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './historial.component.html',
  styleUrls: ['./historial.component.scss']
})
export class HistorialComponent {
  tipo: 'paciente' | 'medico' = 'paciente';
  modo: 'dni' | 'nombre' = 'dni';

  dni = '';
  query = '';

  filasPaciente: HistorialPorPaciente[] = [];
  filasMedico:   HistorialPorMedico[]   = [];

  constructor(private api: HistorialService) {}

  buscar() {
    const useNombre = this.modo === 'nombre';

    if (this.tipo === 'paciente') {
      const call = useNombre
        ? this.api.porPacienteNombre(this.query)
        : this.api.porPacienteDni(this.dni);

      call.subscribe((d: HistorialPorPaciente[]) => {
        this.filasPaciente = (d || []).filter(Boolean);
        this.filasMedico = [];
      });
    } else {
      const call = useNombre
        ? this.api.porMedicoNombre(this.query)
        : this.api.porMedicoDni(this.dni);

      call.subscribe((d: HistorialPorMedico[]) => {
        this.filasMedico = (d || []).filter(Boolean);
        this.filasPaciente = [];
      });
    }
  }
}

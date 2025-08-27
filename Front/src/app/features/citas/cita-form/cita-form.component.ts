import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { CitasService, CitaAgendarResponse } from '../../../core/services/citas.service';
import { MedicosService } from '../../../core/services/medicos.service';
import { PacientesService } from '../../../core/services/pacientes.service';
import { Medico } from '../../../core/models/medico';
import { Paciente } from '../../../core/models/paciente';

@Component({
  selector: 'app-cita-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './cita-form.component.html',
  styleUrls: ['./cita-form.component.scss']
})
export class CitaFormComponent implements OnInit {
  medicos: Medico[] = [];
  pacientes: Paciente[] = [];
  form: FormGroup;
  msg = '';
  codigo: string | null = null;

  constructor(
    private fb: FormBuilder,
    private citas: CitasService,
    private medApi: MedicosService,
    private pacApi: PacientesService
  ) {
    this.form = this.fb.group({
      fecha: ['', Validators.required],
      hora: ['', [Validators.required, Validators.pattern(/^([01]\d|2[0-3]):[0-5]\d$/)]],
      medicoDni: ['', [Validators.required, Validators.pattern(/^\d{7,10}$/)]],
      pacienteDni: ['', [Validators.required, Validators.pattern(/^\d{7,10}$/)]]
    });
  }

  ngOnInit() {
    this.medApi.listar().subscribe(d => this.medicos = d);
    this.pacApi.listar().subscribe(d => this.pacientes = d);
  }

  agendar() {
    if (this.form.invalid) return;
    this.citas.agendar(this.form.value as any).subscribe({
      next: (r: CitaAgendarResponse) => {
        this.codigo = r.codigo;
        this.msg = `Cita creada (código ${r.codigo})`;
        this.form.reset();
      },
      error: e => this.msg = e?.error?.error || 'Error'
    });
  }

  copiarCodigo() {
    if (!this.codigo) return;
    navigator.clipboard?.writeText(this.codigo);
  }
}

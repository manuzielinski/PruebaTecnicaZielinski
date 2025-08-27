import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { PacientesService } from '../../../core/services/pacientes.service';
import { Paciente } from '../../../core/models/paciente';

@Component({
  selector: 'app-pacientes',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './pacientes.component.html',
  styleUrls: ['./pacientes.component.scss']
})
export class PacientesComponent implements OnInit {
  pacientes: Paciente[] = [];
  form: FormGroup;
  loading = false;

  constructor(private fb: FormBuilder, private api: PacientesService) {
    this.form = this.fb.group({
      nombre: ['', [Validators.required, Validators.maxLength(120)]],
      dni: ['', [Validators.required, Validators.pattern(/^\d{7,10}$/)]],
      edad: [null, [Validators.required, Validators.min(0), Validators.max(120)]],
      antecedentes: ['', [Validators.required, Validators.maxLength(500)]]
    });

  }

  ngOnInit(){ this.cargar(); }

  get f() { return this.form.controls; }

  cargar() {
    this.loading = true;
    this.api.listar().subscribe({
      next: d => { this.pacientes = d; this.loading = false; },
      error: _ => this.loading = false
    });
  }

  crear() {
    if (this.form.invalid) return;
    const payload: Paciente = this.form.value as Paciente;
    this.api.crear(payload).subscribe({
      next: _ => { this.form.reset(); this.cargar(); },
      error: err => alert(err?.error?.error || 'Error')
    });
  }
}

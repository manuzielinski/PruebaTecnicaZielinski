import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MedicosService } from '../../../core/services/medicos.service';
import { Medico } from '../../../core/models/medico';

@Component({
  selector: 'app-medicos',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './medicos.component.html',
  styleUrls: ['./medicos.component.scss']
})
export class MedicosComponent implements OnInit {
  medicos: Medico[] = [];
  form: FormGroup;
  loading = false;

  constructor(private fb: FormBuilder, private api: MedicosService) {
    this.form = this.fb.group({
      nombre: ['', [Validators.required, Validators.maxLength(120)]],
      especialidad: ['', [Validators.required, Validators.maxLength(80)]],
      dni: ['', [Validators.required, Validators.pattern(/^\d{7,10}$/)]]
    });
  }

  ngOnInit(){ this.cargar(); }

  get f() { return this.form.controls; }

  cargar() {
    this.loading = true;
    this.api.listar().subscribe({
      next: d => { this.medicos = d; this.loading = false; },
      error: _ => this.loading = false
    });
  }

  crear() {
    if (this.form.invalid) return;
    const payload: Medico = this.form.value as Medico;
    this.api.crear(payload).subscribe({
      next: _ => { this.form.reset(); this.cargar(); },
      error: err => alert(err?.error?.error || 'Error')
    });
  }
}

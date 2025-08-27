import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ConsultasService } from '../../../core/services/consultas.service';

@Component({
  selector: 'app-consulta-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './consulta-form.component.html',
  styleUrls: ['./consulta-form.component.scss']
})
export class ConsultaFormComponent {
  form: FormGroup;
  msg = '';

  constructor(
    private fb: FormBuilder,
    private consultasApi: ConsultasService
  ) {
    this.form = this.fb.group({
      citaCodigo: ['', [Validators.required, Validators.pattern(/^[A-Z0-9]{8,16}$/)]],
      diagnostico: ['', [Validators.required, Validators.maxLength(1000)]],
      tratamiento: ['', [Validators.required, Validators.maxLength(1000)]]
    });
  }

  guardar() {
    if (this.form.invalid) return;

    const payload = {
      ...this.form.value,
      citaCodigo: String(this.form.value.citaCodigo).trim().toUpperCase()
    };

    this.consultasApi.registrar(payload).subscribe({
      next: r => { this.msg = 'Consulta creada con id ' + r.id; this.form.reset(); },
      error: e => this.msg = e?.error?.error || 'Error'
    });
  }
}

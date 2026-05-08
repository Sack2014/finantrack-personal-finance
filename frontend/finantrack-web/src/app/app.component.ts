import { Component, OnInit } from '@angular/core';
import { CommonModule, CurrencyPipe, DatePipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Categoria } from './models/categoria.model';
import { Movimiento, MovimientoRequest, ResumenMensual, TipoMovimiento } from './models/movimiento.model';
import { FinantrackService } from './services/finantrack.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule, CurrencyPipe, DatePipe],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  categorias: Categoria[] = [];
  movimientos: Movimiento[] = [];
  resumen?: ResumenMensual;
  cargando = false;
  mensaje = '';

  formulario: MovimientoRequest = {
    descripcion: '',
    monto: 0,
    tipo: 'GASTO',
    fecha: new Date().toISOString().substring(0, 10),
    categoriaId: 1
  };

  constructor(private readonly finantrackService: FinantrackService) {}

  ngOnInit(): void {
    this.cargarDatos();
  }

  cargarDatos(): void {
    this.cargando = true;
    this.finantrackService.obtenerCategorias().subscribe({
      next: (categorias) => {
        this.categorias = categorias;
        if (categorias.length > 0) {
          this.formulario.categoriaId = categorias[0].id;
        }
      }
    });

    this.finantrackService.obtenerMovimientos().subscribe({
      next: (movimientos) => {
        this.movimientos = movimientos;
        this.cargarResumenActual();
        this.cargando = false;
      },
      error: () => {
        this.mensaje = 'No se pudo conectar con el backend. Verifica que Spring Boot esté ejecutándose.';
        this.cargando = false;
      }
    });
  }

  guardarMovimiento(): void {
    if (!this.formulario.descripcion || this.formulario.monto <= 0) {
      this.mensaje = 'Completa la descripción y un monto mayor que cero.';
      return;
    }

    this.finantrackService.crearMovimiento(this.formulario).subscribe({
      next: () => {
        this.mensaje = 'Movimiento registrado correctamente.';
        this.formulario = {
          descripcion: '',
          monto: 0,
          tipo: 'GASTO',
          fecha: new Date().toISOString().substring(0, 10),
          categoriaId: this.categorias[0]?.id ?? 1
        };
        this.cargarDatos();
      },
      error: () => this.mensaje = 'No se pudo guardar el movimiento.'
    });
  }

  eliminarMovimiento(id: number): void {
    this.finantrackService.eliminarMovimiento(id).subscribe({
      next: () => {
        this.mensaje = 'Movimiento eliminado correctamente.';
        this.cargarDatos();
      },
      error: () => this.mensaje = 'No se pudo eliminar el movimiento.'
    });
  }

  cargarResumenActual(): void {
    const hoy = new Date();
    const mes = hoy.getMonth() + 1;
    const anio = hoy.getFullYear();
    this.finantrackService.obtenerResumenMensual(mes, anio).subscribe({
      next: (resumen) => this.resumen = resumen
    });
  }

  obtenerClaseTipo(tipo: TipoMovimiento): string {
    return tipo === 'INGRESO' ? 'badge ingreso' : 'badge gasto';
  }
}

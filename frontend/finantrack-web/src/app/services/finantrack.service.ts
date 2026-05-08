import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Categoria } from '../models/categoria.model';
import { Movimiento, MovimientoRequest, ResumenMensual } from '../models/movimiento.model';

@Injectable({ providedIn: 'root' })
export class FinantrackService {
  private readonly apiUrl = 'http://localhost:8080/api';

  constructor(private readonly http: HttpClient) {}

  obtenerCategorias(): Observable<Categoria[]> {
    return this.http.get<Categoria[]>(`${this.apiUrl}/categorias`);
  }

  obtenerMovimientos(): Observable<Movimiento[]> {
    return this.http.get<Movimiento[]>(`${this.apiUrl}/movimientos`);
  }

  crearMovimiento(request: MovimientoRequest): Observable<Movimiento> {
    return this.http.post<Movimiento>(`${this.apiUrl}/movimientos`, request);
  }

  eliminarMovimiento(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/movimientos/${id}`);
  }

  obtenerResumenMensual(mes: number, anio: number): Observable<ResumenMensual> {
    return this.http.get<ResumenMensual>(`${this.apiUrl}/resumen/mensual?mes=${mes}&anio=${anio}`);
  }
}

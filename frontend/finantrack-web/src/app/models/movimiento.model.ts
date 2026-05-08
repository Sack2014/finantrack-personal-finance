import { Categoria } from './categoria.model';

export type TipoMovimiento = 'INGRESO' | 'GASTO';

export interface Movimiento {
  id: number;
  descripcion: string;
  monto: number;
  tipo: TipoMovimiento;
  fecha: string;
  categoria: Categoria;
}

export interface MovimientoRequest {
  descripcion: string;
  monto: number;
  tipo: TipoMovimiento;
  fecha: string;
  categoriaId: number;
}

export interface ResumenMensual {
  mes: number;
  anio: number;
  totalIngresos: number;
  totalGastos: number;
  balance: number;
}

package com.finantrack.api.service;

import com.finantrack.api.dto.MovimientoRequest;
import com.finantrack.api.dto.ResumenMensualResponse;
import com.finantrack.api.model.Categoria;
import com.finantrack.api.model.Movimiento;
import com.finantrack.api.model.TipoMovimiento;
import com.finantrack.api.repository.MovimientoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class MovimientoService {

    private final MovimientoRepository movimientoRepository;
    private final CategoriaService categoriaService;

    public MovimientoService(MovimientoRepository movimientoRepository, CategoriaService categoriaService) {
        this.movimientoRepository = movimientoRepository;
        this.categoriaService = categoriaService;
    }

    public List<Movimiento> listar() {
        return movimientoRepository.findAll();
    }

    public Movimiento buscarPorId(Long id) {
        return movimientoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Movimiento no encontrado"));
    }

    public Movimiento crear(MovimientoRequest request) {
        Movimiento movimiento = construirMovimiento(new Movimiento(), request);
        return movimientoRepository.save(movimiento);
    }

    public Movimiento actualizar(Long id, MovimientoRequest request) {
        Movimiento movimiento = buscarPorId(id);
        Movimiento actualizado = construirMovimiento(movimiento, request);
        return movimientoRepository.save(actualizado);
    }

    public void eliminar(Long id) {
        Movimiento movimiento = buscarPorId(id);
        movimientoRepository.delete(movimiento);
    }

    public ResumenMensualResponse obtenerResumenMensual(int mes, int anio) {
        LocalDate inicio = LocalDate.of(anio, mes, 1);
        LocalDate fin = inicio.withDayOfMonth(inicio.lengthOfMonth());

        BigDecimal totalIngresos = sumarPorTipo(TipoMovimiento.INGRESO, inicio, fin);
        BigDecimal totalGastos = sumarPorTipo(TipoMovimiento.GASTO, inicio, fin);

        return new ResumenMensualResponse(mes, anio, totalIngresos, totalGastos);
    }

    private BigDecimal sumarPorTipo(TipoMovimiento tipo, LocalDate inicio, LocalDate fin) {
        return movimientoRepository.findByTipoAndFechaBetween(tipo, inicio, fin)
                .stream()
                .map(Movimiento::getMonto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private Movimiento construirMovimiento(Movimiento movimiento, MovimientoRequest request) {
        Categoria categoria = categoriaService.buscarPorId(request.getCategoriaId());
        movimiento.setDescripcion(request.getDescripcion());
        movimiento.setMonto(request.getMonto());
        movimiento.setTipo(request.getTipo());
        movimiento.setFecha(request.getFecha());
        movimiento.setCategoria(categoria);
        return movimiento;
    }
}

package com.finantrack.api.repository;

import com.finantrack.api.model.Movimiento;
import com.finantrack.api.model.TipoMovimiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
    List<Movimiento> findByFechaBetween(LocalDate inicio, LocalDate fin);
    List<Movimiento> findByTipoAndFechaBetween(TipoMovimiento tipo, LocalDate inicio, LocalDate fin);
}

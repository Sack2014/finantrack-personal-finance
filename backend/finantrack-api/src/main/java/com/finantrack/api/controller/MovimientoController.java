package com.finantrack.api.controller;

import com.finantrack.api.dto.MovimientoRequest;
import com.finantrack.api.model.Movimiento;
import com.finantrack.api.service.MovimientoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
@CrossOrigin(origins = "http://localhost:4200")
public class MovimientoController {

    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @GetMapping
    public List<Movimiento> listar() {
        return movimientoService.listar();
    }

    @GetMapping("/{id}")
    public Movimiento buscarPorId(@PathVariable Long id) {
        return movimientoService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Movimiento> crear(@Valid @RequestBody MovimientoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimientoService.crear(request));
    }

    @PutMapping("/{id}")
    public Movimiento actualizar(@PathVariable Long id, @Valid @RequestBody MovimientoRequest request) {
        return movimientoService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        movimientoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

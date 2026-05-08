package com.finantrack.api.controller;

import com.finantrack.api.dto.ResumenMensualResponse;
import com.finantrack.api.service.MovimientoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resumen")
@CrossOrigin(origins = "http://localhost:4200")
public class ResumenController {

    private final MovimientoService movimientoService;

    public ResumenController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @GetMapping("/mensual")
    public ResumenMensualResponse obtenerResumenMensual(@RequestParam int mes, @RequestParam int anio) {
        return movimientoService.obtenerResumenMensual(mes, anio);
    }
}

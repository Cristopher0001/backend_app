package com.example.producto_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.producto_service.dto.ProgresoDTO;
import com.example.producto_service.model.Progreso;
import com.example.producto_service.service.ProgresoService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/progreso")
@CrossOrigin(origins = "*")
public class ProgresoController {

    private final ProgresoService progresoService;

    public ProgresoController(ProgresoService progresoService) {
        this.progresoService = progresoService;
    }

    @PostMapping
    public ResponseEntity<ProgresoDTO> crearProgreso(@RequestBody ProgresoDTO dto) {
        Progreso nuevo = progresoService.guardar(dto.toModel());
        return ResponseEntity.ok(ProgresoDTO.fromModel(nuevo));
    }

    @GetMapping
    public ResponseEntity<List<ProgresoDTO>> listarProgresos() {
        List<ProgresoDTO> dtos = progresoService.listar()
                .stream()
                .map(ProgresoDTO::fromModel)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProgresoDTO> actualizarProgreso(@PathVariable Long id, @RequestBody ProgresoDTO dto) {
        Progreso actualizado = progresoService.actualizar(id, dto.toModel());
        return ResponseEntity.ok(ProgresoDTO.fromModel(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProgreso(@PathVariable Long id) {
        progresoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
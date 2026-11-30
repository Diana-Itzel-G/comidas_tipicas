package com.itzel.comidastipicas.controller;

import com.itzel.comidastipicas.dto.PlatilloDTO;
import com.itzel.comidastipicas.service.PlatilloService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/platillos")
public class PlatilloController {

    private final PlatilloService service;

    public PlatilloController(PlatilloService service) {
        this.service = service;
    }

    @GetMapping
    public List<PlatilloDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlatilloDTO> porId(@PathVariable Integer id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/estado/{estado}")
    public List<PlatilloDTO> porEstado(@PathVariable String estado) {
        return service.porEstado(estado);
    }

    @GetMapping("/categoria/{categoria}")
    public List<PlatilloDTO> porCategoria(@PathVariable String categoria) {
        return service.porCategoria(categoria);
    }

    @GetMapping("/destacados")
    public List<PlatilloDTO> destacados() {
        return service.destacados();
    }

    @PostMapping
    public ResponseEntity<PlatilloDTO> crear(@RequestBody PlatilloDTO body) {
        return ResponseEntity.status(201).body(service.guardar(body));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlatilloDTO> actualizar(@PathVariable Integer id,
                                                  @RequestBody PlatilloDTO body) {
        return service.actualizar(id, body)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        return service.eliminar(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}

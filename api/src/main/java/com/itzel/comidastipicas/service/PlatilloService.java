package com.itzel.comidastipicas.service;

import com.itzel.comidastipicas.dto.PlatilloDTO;
import com.itzel.comidastipicas.model.Ingrediente;
import com.itzel.comidastipicas.model.Paso;
import com.itzel.comidastipicas.model.Platillo;
import com.itzel.comidastipicas.repository.PlatilloRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class PlatilloService {

    private final PlatilloRepository repository;

    public PlatilloService(PlatilloRepository repository) {
        this.repository = repository;
    }

    public List<PlatilloDTO> listar() {
        return aDTO(repository.findAllByOrderByIdAsc());
    }

    public Optional<PlatilloDTO> buscarPorId(Integer id) {
        return repository.findById(id).map(this::aDTO);
    }

    public List<PlatilloDTO> porEstado(String estado) {
        return aDTO(repository.findByEstadoIgnoreCaseOrderByIdAsc(estado));
    }

    public List<PlatilloDTO> porCategoria(String categoria) {
        return aDTO(repository.findByCategoriaIgnoreCaseOrderByIdAsc(categoria));
    }

    public List<PlatilloDTO> destacados() {
        return aDTO(repository.findByDestacadoTrueOrderByIdAsc());
    }

    @Transactional
    public PlatilloDTO guardar(PlatilloDTO body) {
        validar(body);
        Platillo nuevo = new Platillo();
        copiarDatos(body, nuevo);
        agregarListas(body, nuevo);
        return aDTO(repository.save(nuevo));
    }

    @Transactional
    public Optional<PlatilloDTO> actualizar(Integer id, PlatilloDTO body) {
        validar(body);
        return repository.findById(id).map(existente -> {
            copiarDatos(body, existente);
            existente.getIngredientes().clear();
            existente.getPasos().clear();
            repository.flush();
            agregarListas(body, existente);
            return aDTO(repository.save(existente));
        });
    }

    @Transactional
    public boolean eliminar(Integer id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    private void validar(PlatilloDTO body) {
        List<String> faltan = new ArrayList<>();
        if (vacio(body.nombre())) faltan.add("nombre");
        if (vacio(body.estado())) faltan.add("estado");
        if (vacio(body.region())) faltan.add("region");
        if (vacio(body.categoria())) faltan.add("categoria");
        if (vacio(body.imagen())) faltan.add("imagen");
        if (vacio(body.descripcion())) faltan.add("descripcion");
        if (vacio(body.tiempo())) faltan.add("tiempo");
        if (!faltan.isEmpty()) {
            throw new IllegalArgumentException("Faltan campos obligatorios: " + String.join(", ", faltan));
        }
    }

    private boolean vacio(String valor) {
        return valor == null || valor.isBlank();
    }

    private void copiarDatos(PlatilloDTO origen, Platillo destino) {
        destino.setNombre(origen.nombre().trim());
        destino.setEstado(origen.estado().trim());
        destino.setRegion(origen.region().trim());
        destino.setCategoria(origen.categoria().trim());
        destino.setImagen(origen.imagen().trim());
        destino.setDescripcion(origen.descripcion().trim());
        destino.setTiempo(origen.tiempo().trim());
        destino.setDestacado(Boolean.TRUE.equals(origen.destacado()));
    }

    private void agregarListas(PlatilloDTO origen, Platillo destino) {
        List<String> ingredientes = origen.ingredientes() == null ? List.of() : origen.ingredientes();
        for (int i = 0; i < ingredientes.size(); i++) {
            destino.getIngredientes().add(new Ingrediente(destino, i + 1, ingredientes.get(i)));
        }
        List<String> pasos = origen.pasos() == null ? List.of() : origen.pasos();
        for (int i = 0; i < pasos.size(); i++) {
            destino.getPasos().add(new Paso(destino, i + 1, pasos.get(i)));
        }
    }

    private List<PlatilloDTO> aDTO(List<Platillo> platillos) {
        return platillos.stream().map(this::aDTO).toList();
    }

    private PlatilloDTO aDTO(Platillo p) {
        return new PlatilloDTO(
                p.getId(),
                p.getNombre(),
                p.getEstado(),
                p.getRegion(),
                p.getCategoria(),
                p.getImagen(),
                p.getDescripcion(),
                p.getTiempo(),
                Boolean.TRUE.equals(p.getDestacado()),
                p.getIngredientes().stream().map(Ingrediente::getTexto).toList(),
                p.getPasos().stream().map(Paso::getTexto).toList());
    }
}

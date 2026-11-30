package com.itzel.comidastipicas.service;

import com.itzel.comidastipicas.dto.PlatilloDTO;
import com.itzel.comidastipicas.model.Platillo;
import com.itzel.comidastipicas.repository.PlatilloRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

@Service
public class PlatilloService {

    private final PlatilloRepository repository;

    public PlatilloService(PlatilloRepository repository) {
        this.repository = repository;
    }

    public List<PlatilloDTO> listar() {
        return filtrar(p -> true);
    }

    public Optional<PlatilloDTO> buscarPorId(Integer id) {
        return repository.findById(id).map(this::aDTO);
    }

    public List<PlatilloDTO> porEstado(String estado) {
        return filtrar(p -> p.getEstado().equalsIgnoreCase(estado));
    }

    public List<PlatilloDTO> porCategoria(String categoria) {
        return filtrar(p -> p.getCategoria().equalsIgnoreCase(categoria));
    }

    public List<PlatilloDTO> destacados() {
        return filtrar(p -> Boolean.TRUE.equals(p.getDestacado()));
    }

    public PlatilloDTO guardar(PlatilloDTO body) {
        validar(body);
        Platillo nuevo = new Platillo();
        copiar(body, nuevo);
        return aDTO(repository.save(nuevo));
    }

    public Optional<PlatilloDTO> actualizar(Integer id, PlatilloDTO body) {
        validar(body);
        return repository.findById(id).map(existente -> {
            copiar(body, existente);
            return aDTO(repository.save(existente));
        });
    }

    public boolean eliminar(Integer id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    private List<PlatilloDTO> filtrar(Predicate<Platillo> condicion) {
        return repository.findAll().stream().filter(condicion).map(this::aDTO).toList();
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

    private void copiar(PlatilloDTO origen, Platillo destino) {
        destino.setNombre(origen.nombre().trim());
        destino.setEstado(origen.estado().trim());
        destino.setRegion(origen.region().trim());
        destino.setCategoria(origen.categoria().trim());
        destino.setImagen(origen.imagen().trim());
        destino.setDescripcion(origen.descripcion().trim());
        destino.setTiempo(origen.tiempo().trim());
        destino.setDestacado(Boolean.TRUE.equals(origen.destacado()));
        destino.setIngredientes(origen.ingredientes() == null ? new ArrayList<>() : new ArrayList<>(origen.ingredientes()));
        destino.setPasos(origen.pasos() == null ? new ArrayList<>() : new ArrayList<>(origen.pasos()));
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
                List.copyOf(p.getIngredientes()),
                List.copyOf(p.getPasos()));
    }
}

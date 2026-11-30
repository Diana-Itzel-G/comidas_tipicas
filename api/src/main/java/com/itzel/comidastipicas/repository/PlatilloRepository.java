package com.itzel.comidastipicas.repository;

import com.itzel.comidastipicas.model.Platillo;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class PlatilloRepository {

    private final Map<Integer, Platillo> platillos = new TreeMap<>();
    private final AtomicInteger siguienteId = new AtomicInteger(1);

    public PlatilloRepository(JsonMapper mapper) throws IOException {
        try (InputStream datos = new ClassPathResource("data/platillos.json").getInputStream()) {
            List<Platillo> iniciales = mapper.readValue(datos, new TypeReference<List<Platillo>>() {});
            for (Platillo p : iniciales) {
                platillos.put(p.getId(), p);
                siguienteId.set(Math.max(siguienteId.get(), p.getId() + 1));
            }
        }
    }

    public synchronized List<Platillo> findAll() {
        return new ArrayList<>(platillos.values());
    }

    public synchronized Optional<Platillo> findById(Integer id) {
        return Optional.ofNullable(platillos.get(id));
    }

    public synchronized Platillo save(Platillo platillo) {
        if (platillo.getId() == null) {
            platillo.setId(siguienteId.getAndIncrement());
        }
        platillos.put(platillo.getId(), platillo);
        return platillo;
    }

    public synchronized boolean existsById(Integer id) {
        return platillos.containsKey(id);
    }

    public synchronized void deleteById(Integer id) {
        platillos.remove(id);
    }
}

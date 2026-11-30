package com.itzel.comidastipicas.dto;

import java.util.List;

public record PlatilloDTO(Integer id, String nombre, String estado, String region,
                          String categoria, String imagen, String descripcion,
                          String tiempo, Boolean destacado,
                          List<String> ingredientes, List<String> pasos) {}

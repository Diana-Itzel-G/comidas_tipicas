package com.itzel.comidastipicas.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class Platillo {
    private Integer id;
    private String nombre;
    private String estado;
    private String region;
    private String categoria;
    private String imagen;
    private String descripcion;
    private String tiempo;
    private Boolean destacado = false;
    private List<String> ingredientes = new ArrayList<>();
    private List<String> pasos = new ArrayList<>();
}

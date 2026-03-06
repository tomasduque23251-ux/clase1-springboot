package com.ces2.clase1.modelos;

public class DisenadorModas extends Disenador {
    public DisenadorModas(String nombre, String especialidad) {
        super(nombre, especialidad);
    }

    @Override
    public String realizarTrabajo() {
        return "Diseñador de modas " + getNombre() + " diseña " + getEspecialidad();
    }
}
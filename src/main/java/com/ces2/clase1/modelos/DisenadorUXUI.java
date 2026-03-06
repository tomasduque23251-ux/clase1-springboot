package com.ces2.clase1.modelos;

public class DisenadorUXUI extends Disenador {
    public DisenadorUXUI(String nombre, String especialidad) {
        super(nombre, especialidad);
    }

    @Override
    public String realizarTrabajo() {
        return "Diseñador UX/UI " + getNombre() + " trabaja en " + getEspecialidad();
    }
}
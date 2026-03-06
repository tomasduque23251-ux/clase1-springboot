package com.ces2.clase1.modelos;

public class DisenadorGrafico extends Disenador {
    public DisenadorGrafico(String nombre, String especialidad) {
        super(nombre, especialidad);
    }

    @Override
    public String realizarTrabajo() {
        return "Diseñador gráfico " + getNombre() + " crea " + getEspecialidad();
    }
}
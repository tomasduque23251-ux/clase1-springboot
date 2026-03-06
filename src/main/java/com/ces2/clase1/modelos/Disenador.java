package com.ces2.clase1.modelos;

public abstract class Disenador {
    private String nombre;
    private String especialidad;

    public Disenador(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public abstract String realizarTrabajo();
}
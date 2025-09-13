package com.ces2.taller.ces2.models;



public class Curso {
    private final String nombre;
    private final int creditos;

    public Curso(String nombre, int creditos) {
        this.nombre = nombre;
        this.creditos = creditos;

    }

    public String getNombre() {
        return nombre;

    }
    public int getCreditos() {
        return creditos;
    }

    @Override
    public String toString() {
        return String.format("Nombre: %s", nombre);
    }
}

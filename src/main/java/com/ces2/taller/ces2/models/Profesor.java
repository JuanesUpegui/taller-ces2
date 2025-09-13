package com.ces2.taller.ces2.models;


import java.util.List;
import java.util.jar.JarFile;

public class Profesor {
    public static JarFile Lista;
    private final String nombre;
    private final String departamento;
    private final List<Curso> cursos;

    public Profesor (final String nombre, final String departamento, final List<Curso> cursos) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.cursos = cursos;

    }

    public String getNombre()
    {
        return nombre;
    }
    public String getDepartamento()
    {
        return departamento;
    }

    public List<Curso> getCursos() {
        return cursos;

    }

    @Override

    public String toString() {
        return String.format("profesor: %s, departamento: %s, cursos: %s", nombre, departamento, cursos);
    }


}









package com.ces2.taller.ces2.repositories;

import com.ces2.taller.ces2.models.Curso;
import com.ces2.taller.ces2.models.Profesor;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Profesores {

    private final List<Profesor> profesores = Arrays.asList(
            new Profesor("Juan Pérez", "Matemáticas",
                    Arrays.asList(new Curso("Álgebra", 4), new Curso("Cálculo I", 5))),

            new Profesor("Ana Gómez", "Lenguas",
                    Arrays.asList(new Curso("Inglés I", 3), new Curso("Inglés II", 3), new Curso("Francés", 4))),

            new Profesor("Carlos Ramírez", "Ingeniería",
                    Arrays.asList(new Curso("Programación I", 5), new Curso("Estructuras de Datos", 4))),

            new Profesor("Laura Torres", "Ciencias Sociales",
                    Arrays.asList(new Curso("Historia Universal", 3))),

            new Profesor("María Rodríguez", "Filosofía",
                    Arrays.asList(new Curso("Ética", 2), new Curso("Lógica", 3))),

            new Profesor("Pedro Martínez", "Deportes",
                    Arrays.asList(new Curso("Fútbol", 2), new Curso("Baloncesto", 2))),

            new Profesor("Diana López", "Arte",
                    Arrays.asList(new Curso("Pintura", 3), new Curso("Escultura", 3), new Curso("Historia del Arte", 4))),

            new Profesor("Jorge Sánchez", "Ingeniería",
                    Arrays.asList(new Curso("Bases de Datos", 5), new Curso("Sistemas Operativos", 4))),

            new Profesor("Paula Herrera", "Música",
                    Arrays.asList(new Curso("Teoría Musical", 3), new Curso("Piano", 2), new Curso("Guitarra", 2))),

            new Profesor("Andrés Morales", "Química",
                    Arrays.asList(new Curso("Química Orgánica", 5), new Curso("Química Inorgánica", 4))),

            new Profesor("Carolina Díaz", "Biología",
                    Arrays.asList(new Curso("Botánica", 3), new Curso("Zoología", 3))),

            new Profesor("Felipe Castro", "Ingeniería",
                    Arrays.asList(new Curso("Redes de Computadores", 4), new Curso("Seguridad Informática", 4))),

            new Profesor("Camila Vega", "Economía",
                    Arrays.asList(new Curso("Microeconomía", 3), new Curso("Macroeconomía", 3))),

            new Profesor("Miguel Ríos", "Derecho",
                    Arrays.asList(new Curso("Derecho Penal", 4), new Curso("Derecho Civil", 4))),

            new Profesor("Valentina Ruiz", "Literatura",
                    Arrays.asList(new Curso("Literatura Universal", 3), new Curso("Poesía Moderna", 2))),

            new Profesor("Ricardo Jiménez", "Ingeniería",
                    Collections.emptyList()), // sin cursos

            new Profesor("Natalia Méndez", "Historia",
                    Arrays.asList(new Curso("Historia de América", 3), new Curso("Historia de Colombia", 3))),

            new Profesor("José Ramírez", "Ingeniería",
                    Arrays.asList(new Curso("Inteligencia Artificial", 5), new Curso("Aprendizaje Automático", 5))),

            new Profesor("Fernanda Silva", "Arquitectura",
                    Arrays.asList(new Curso("Diseño Arquitectónico", 4))),

            new Profesor("Luis Torres", "Ingeniería",
                    Collections.emptyList()) // sin cursos
    );

    public List<Profesor> getProfesores() {
        return profesores;
    }
}


package com.ces2.taller.ces2.controllers;


import com.ces2.taller.ces2.models.Curso;
import com.ces2.taller.ces2.models.Profesor;
import com.ces2.taller.ces2.repositories.Profesores;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class profesorControler {
    private final Profesores repo = new Profesores();

    @GetMapping("/vista1")
    public String getPeticion1(Model model) {
        String nombres = repo.getProfesores()
                .stream()
                .map(Profesor::getNombre)
                .collect(Collectors.joining(", "));
        model.addAttribute("resultado", nombres);

        return "vista1";


    }
    @GetMapping("/peticion2")
    public String getPeticion2(Model model) {
        DoubleSummaryStatistics estadisticas = repo.getProfesores()
                .stream()
                .collect(Collectors.summarizingDouble(profesor -> profesor.getCursos().size()));

        model.addAttribute("conteo", estadisticas.getCount());
        model.addAttribute("suma", estadisticas.getSum());
        model.addAttribute("promedio", estadisticas.getAverage());
        model.addAttribute("min", estadisticas.getMin());
        model.addAttribute("max", estadisticas.getMax());

        return "vista2";
    }
    @GetMapping("/peticion3")
    public String getPeticion3(Model model) {
        List<String> nombresCursos = repo.getProfesores()
                .stream()
                .flatMap(profesor -> profesor.getCursos().stream())
                .map(Curso::getNombre)
                .toList();

        model.addAttribute("cursos", nombresCursos);

        return "vista3";
    }

    @GetMapping("/peticion4")
    public String getPeticion4(Model model) {

        Boolean sinCursos = repo.getProfesores().stream()
                .anyMatch(profesor -> profesor.getCursos().isEmpty());

        // ¿Existe algún profesor con más de 2 cursos?
        Boolean masDeDos = repo.getProfesores().stream()
                .anyMatch(profesor -> profesor.getCursos().size() > 2);

        model.addAttribute("sinCursos", sinCursos);
        model.addAttribute("masDeDos", masDeDos);

        return "vista4";
    }

    @GetMapping("/peticion5")
    public String getPeticion5(Model model) {

        List<Curso> cursos = repo.getProfesores().stream()
                .flatMap(profesor -> profesor.getCursos().stream())
                .toList();


        Curso cursoMasLargo = cursos.stream()
                .max(Comparator.comparingInt(Curso::getCreditos))
                .orElse(null); // en caso de que la lista esté vacía


        model.addAttribute("cursoMasLargo", cursoMasLargo);

        return "vista5";
    }




}














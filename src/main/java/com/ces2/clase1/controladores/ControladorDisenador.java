package com.ces2.clase1.controladores;

import com.ces2.clase1.modelos.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ControladorDisenador {

    @GetMapping("/ejemploDisenadores")
    public String ejemploDisenadores(Model model){

        StringBuilder resultado = new StringBuilder();

        List<Disenador> disenadores = new ArrayList<>();

        disenadores.add(new DisenadorGrafico("Carlos", "Logotipos"));
        disenadores.add(new DisenadorUXUI("Laura", "Aplicaciones móviles"));
        disenadores.add(new DisenadorModas("Mateo", "Ropa deportiva"));

        resultado.append("Trabajos de los diseñadores:<br>");

        for (Disenador d : disenadores) {
            resultado.append(d.realizarTrabajo()).append("<br>");
        }

        model.addAttribute("resultado", resultado);

        return "vista5";
    }
}
package codelogic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PracticaController {

    @GetMapping("/practica")
    public String mostrarPractica() {
        return "practica";
    }

    @PostMapping("/practica/edad")
    public String validarEdad(@RequestParam int edad, Model model) {
        String mensaje = (edad >= 18) ? "Es mayor de edad." : "Es menor de edad.";
        model.addAttribute("resultadoPractica", mensaje);
        return "practica";
    }
}

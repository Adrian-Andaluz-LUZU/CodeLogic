package codelogic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EvaluacionController {

    @GetMapping("/evaluacion")
    public String mostrarEvaluacion() {
        return "evaluacion";
    }

    @PostMapping("/evaluacion/calificar")
    public String calificar(@RequestParam(required = false) Integer aciertos, Model model) {
        int puntaje = (aciertos != null) ? aciertos : 0;
        model.addAttribute("puntaje", puntaje);
        return "evaluacion";
    }
}

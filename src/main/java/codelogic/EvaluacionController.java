package codelogic.controller;

import codelogic.model.Pregunta;
import codelogic.service.EvaluacionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Evaluación paso a paso: se muestra una pregunta a la vez y las respuestas
 * se guardan en la sesión. Al responder la última se muestra la calificación
 * y la revisión de cada pregunta.
 */
@Controller
public class EvaluacionController {

    private static final String SESION_RESPUESTAS = "evaluacionRespuestas";

    private final EvaluacionService evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    @GetMapping("/evaluacion")
    public String mostrarEvaluacion(HttpSession session, Model model) {
        List<String> respuestas = respuestas(session);
        int total = evaluacionService.totalPreguntas();
        model.addAttribute("total", total);

        if (respuestas.size() < total) {
            int indice = respuestas.size();
            model.addAttribute("terminada", false);
            model.addAttribute("pregunta", evaluacionService.obtenerPregunta(indice));
            model.addAttribute("numero", indice + 1);
            model.addAttribute("progreso", indice * 100 / total);
            return "evaluacion";
        }

        int puntaje = evaluacionService.calificar(respuestas);
        List<Map<String, Object>> revision = new ArrayList<>();
        for (int i = 0; i < total; i++) {
            Pregunta p = evaluacionService.obtenerPregunta(i);
            Map<String, Object> fila = new HashMap<>();
            fila.put("pregunta", p);
            fila.put("elegida", respuestas.get(i));
            fila.put("correcta", p.getRespuestaCorrecta().equals(respuestas.get(i)));
            revision.add(fila);
        }
        model.addAttribute("terminada", true);
        model.addAttribute("puntaje", puntaje);
        model.addAttribute("nota", evaluacionService.notaSobreDiez(puntaje));
        model.addAttribute("aprobado", puntaje >= total * 0.7);
        model.addAttribute("mensaje", evaluacionService.retroalimentacion(puntaje));
        model.addAttribute("revision", revision);
        model.addAttribute("progreso", 100);
        return "evaluacion";
    }

    @PostMapping("/evaluacion/responder")
    public String responder(@RequestParam(required = false) String respuesta, HttpSession session,
                            RedirectAttributes redirect) {
        List<String> respuestas = respuestas(session);
        int indice = respuestas.size();
        if (indice < evaluacionService.totalPreguntas()) {
            if (evaluacionService.esOpcionValida(indice, respuesta)) {
                respuestas.add(respuesta);
            } else {
                redirect.addFlashAttribute("error", "Selecciona una opción antes de continuar.");
            }
        }
        return "redirect:/evaluacion";
    }

    @PostMapping("/evaluacion/anterior")
    public String anterior(HttpSession session) {
        List<String> respuestas = respuestas(session);
        if (!respuestas.isEmpty() && respuestas.size() < evaluacionService.totalPreguntas()) {
            respuestas.remove(respuestas.size() - 1);
        }
        return "redirect:/evaluacion";
    }

    @PostMapping("/evaluacion/reiniciar")
    public String reiniciar(HttpSession session) {
        session.removeAttribute(SESION_RESPUESTAS);
        return "redirect:/evaluacion";
    }

    @SuppressWarnings("unchecked")
    private List<String> respuestas(HttpSession session) {
        Object valor = session.getAttribute(SESION_RESPUESTAS);
        if (valor == null) {
            valor = new ArrayList<String>();
            session.setAttribute(SESION_RESPUESTAS, valor);
        }
        return (List<String>) valor;
    }
}

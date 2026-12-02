package codelogic.controller;

import codelogic.model.Ejercicio;
import codelogic.model.Resultado;
import codelogic.model.Tema;
import codelogic.service.PracticaService;
import codelogic.service.TemaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@Controller
public class PracticaController {

    private static final String SESION_INTENTOS = "practicaIntentos";
    private static final String SESION_RESULTADOS = "practicaResultados";

    private final PracticaService practicaService;
    private final TemaService temaService;

    public PracticaController(PracticaService practicaService, TemaService temaService) {
        this.practicaService = practicaService;
        this.temaService = temaService;
    }

    /** Muestra un reto a la vez: /practica?reto=N (por defecto el 1). */
    @GetMapping("/practica")
    public String mostrarPractica(@RequestParam(required = false) Integer reto, HttpSession session, Model model) {
        Ejercicio ejercicio = (reto != null) ? practicaService.obtenerReto(reto) : null;
        if (ejercicio == null) {
            ejercicio = practicaService.obtenerReto(1);
        }
        int id = ejercicio.getId();
        int intentos = intentos(session).getOrDefault(id, 0);
        Resultado resultado = resultados(session).get(id);
        boolean resuelto = resultado != null && resultado.isEsCorrecto();
        boolean terminado = resuelto || intentos >= PracticaService.MAX_INTENTOS;

        Map<Integer, String> estados = new LinkedHashMap<>();
        for (Ejercicio e : practicaService.obtenerRetos()) {
            estados.put(e.getId(), estado(session, e.getId()));
        }

        model.addAttribute("retos", practicaService.obtenerRetos());
        model.addAttribute("estados", estados);
        model.addAttribute("reto", ejercicio);
        model.addAttribute("intentos", intentos);
        model.addAttribute("maxIntentos", PracticaService.MAX_INTENTOS);
        model.addAttribute("restantes", PracticaService.MAX_INTENTOS - intentos);
        model.addAttribute("resultado", resultado);
        model.addAttribute("resuelto", resuelto);
        model.addAttribute("terminado", terminado);
        model.addAttribute("codigo", resultado != null ? resultado.getValorIngresado() : ejercicio.getCodigoInicial());
        model.addAttribute("siguiente", practicaService.obtenerReto(id + 1));
        return "practica";
    }

    @PostMapping("/practica/comprobar")
    public String comprobar(@RequestParam int reto, @RequestParam(required = false) String codigo,
                            HttpSession session) {
        Ejercicio ejercicio = practicaService.obtenerReto(reto);
        if (ejercicio == null) {
            return "redirect:/practica";
        }
        Map<Integer, Integer> intentos = intentos(session);
        Map<Integer, Resultado> resultados = resultados(session);
        int usados = intentos.getOrDefault(reto, 0);
        Resultado anterior = resultados.get(reto);
        boolean terminado = (anterior != null && anterior.isEsCorrecto()) || usados >= PracticaService.MAX_INTENTOS;

        if (!terminado) {
            Resultado resultado = practicaService.comprobar(ejercicio, codigo);
            // Un envío vacío no gasta intento.
            if (resultado.isEsCorrecto() || !practicaVacia(codigo)) {
                intentos.put(reto, usados + 1);
            }
            resultados.put(reto, resultado);
        }
        return "redirect:/practica?reto=" + reto + "#consola";
    }

    @PostMapping("/practica/reiniciar")
    public String reiniciar(@RequestParam int reto, HttpSession session) {
        intentos(session).remove(reto);
        resultados(session).remove(reto);
        return "redirect:/practica?reto=" + reto + "#consola";
    }

    /** Consola de la lección: comprueba el ejercicio del módulo y responde en JSON. */
    @PostMapping("/leccion/comprobar")
    @ResponseBody
    public Map<String, Object> comprobarLeccion(@RequestParam int id, @RequestParam(required = false) String codigo) {
        Tema tema = temaService.obtenerTemaPorId(id);
        Map<String, Object> respuesta = new HashMap<>();
        if (tema == null || tema.getEjercicio() == null) {
            respuesta.put("correcto", false);
            respuesta.put("mensaje", "No se encontró el ejercicio de esta lección.");
            respuesta.put("salida", "");
            return respuesta;
        }
        Resultado r = practicaService.comprobar(tema.getEjercicio(), codigo);
        respuesta.put("correcto", r.isEsCorrecto());
        respuesta.put("mensaje", r.getMensaje());
        respuesta.put("salida", r.getSalida());
        return respuesta;
    }

    private static boolean practicaVacia(String codigo) {
        return codigo == null || codigo.isBlank();
    }

    private String estado(HttpSession session, int id) {
        Resultado r = resultados(session).get(id);
        int usados = intentos(session).getOrDefault(id, 0);
        if (r != null && r.isEsCorrecto()) {
            return "resuelto";
        }
        if (usados >= PracticaService.MAX_INTENTOS) {
            return "agotado";
        }
        return usados > 0 ? "en-curso" : "pendiente";
    }

    @SuppressWarnings("unchecked")
    private Map<Integer, Integer> intentos(HttpSession session) {
        Object valor = session.getAttribute(SESION_INTENTOS);
        if (valor == null) {
            valor = new HashMap<Integer, Integer>();
            session.setAttribute(SESION_INTENTOS, valor);
        }
        return (Map<Integer, Integer>) valor;
    }

    @SuppressWarnings("unchecked")
    private Map<Integer, Resultado> resultados(HttpSession session) {
        Object valor = session.getAttribute(SESION_RESULTADOS);
        if (valor == null) {
            valor = new HashMap<Integer, Resultado>();
            session.setAttribute(SESION_RESULTADOS, valor);
        }
        return (Map<Integer, Resultado>) valor;
    }
}

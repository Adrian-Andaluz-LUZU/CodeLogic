package codelogic.controller;

import codelogic.model.Tema;
import codelogic.service.EvaluacionService;
import codelogic.service.PracticaService;
import codelogic.service.TemaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final TemaService temaService;
    private final PracticaService practicaService;
    private final EvaluacionService evaluacionService;

    public HomeController(TemaService temaService, PracticaService practicaService,
                          EvaluacionService evaluacionService) {
        this.temaService = temaService;
        this.practicaService = practicaService;
        this.evaluacionService = evaluacionService;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("temas", temaService.obtenerTemas());
        model.addAttribute("totalSecciones", temaService.contarSecciones());
        model.addAttribute("totalRetos", practicaService.obtenerRetos().size());
        model.addAttribute("totalPreguntas", evaluacionService.totalPreguntas());
        model.addAttribute("totalConceptos", temaService.obtenerConceptos().size());
        return "index";
    }

    @GetMapping("/modulos")
    public String modulos(Model model) {
        model.addAttribute("temas", temaService.obtenerTemas());
        return "modulos";
    }

    /**
     * Muestra una sola lección: la del módulo indicado con ?id=N.
     * Sin id, o con un id que no existe, muestra la del módulo 1.
     */
    @GetMapping("/leccion")
    public String leccion(@RequestParam(required = false) Integer id, Model model) {
        Tema tema = (id != null) ? temaService.obtenerTemaPorId(id) : null;
        if (tema == null) {
            tema = temaService.obtenerTemaPorId(1);
        }
        model.addAttribute("temas", temaService.obtenerTemas());
        model.addAttribute("tema", tema);
        model.addAttribute("anterior", temaService.obtenerTemaPorId(tema.getId() - 1));
        model.addAttribute("siguiente", temaService.obtenerTemaPorId(tema.getId() + 1));
        return "leccion";
    }

    @GetMapping("/glosario")
    public String glosario(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("conceptos", temaService.buscarConceptos(q));
        model.addAttribute("total", temaService.obtenerConceptos().size());
        model.addAttribute("q", q == null ? "" : q);
        return "glosario";
    }
}

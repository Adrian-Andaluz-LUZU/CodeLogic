package codelogic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String inicio() {
        return "inicio";
    }

    @GetMapping("/modulos")
    public String modulos() {
        return "modulos";
    }

    @GetMapping("/leccion")
    public String leccion() {
        return "leccion";
    }

    @GetMapping("/glosario")
    public String glosario() {
        return "glosario";
    }
}

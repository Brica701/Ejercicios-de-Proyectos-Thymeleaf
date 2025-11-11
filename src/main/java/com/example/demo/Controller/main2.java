package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class main2 {
    @GetMapping("/index2")
    public String mostrarFormulario() {
        return "index2";
    }

    @PostMapping("/saludo")
    public String procesarFormulario(@RequestParam String nombre,
                                     @RequestParam String idioma,
                                     Model model) {

        String saludo;

        switch (idioma) {
            case "es":
                saludo = "Hola " + nombre + "!";
                break;
            case "en":
                saludo = "Hello " + nombre + "!";
                break;
            case "pt":
                saludo = "Olá " + nombre + "!";
                break;
            default:
                saludo = "Hola " + nombre + "!";
        }

        model.addAttribute("saludo", saludo);
        return "saludo";
    }
}

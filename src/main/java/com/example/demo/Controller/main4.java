package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class main4 {
    private static final double TIPO_CAMBIO = 0.92; // 1 dólar = 0.92 euros (ejemplo)

    @GetMapping("/index4")
    public String mostrarFormulario() {
        return "index4"; // Renderiza conversor.html
    }

    @PostMapping("/convertir")
    public String convertirDolaresAEuros(@RequestParam("dolares") double dolares,
                                         Model model) {
        double euros = dolares * TIPO_CAMBIO;
        model.addAttribute("dolares", dolares);
        model.addAttribute("euros", String.format("%.2f", euros));
        return "resultadoConversor"; // Renderiza resultadoConversor.html
    }
}

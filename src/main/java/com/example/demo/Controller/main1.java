package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class main1 {
    @GetMapping("/index")
    public String mostrarDatos(Model model) {
        model.addAttribute("nombre", "Isaac Cruz");
        model.addAttribute("ciudad", "Malaga");
        model.addAttribute("profesion", "Técnica en mecánica automotriz");
        model.addAttribute("pasion", "Los autos y la ingeniería");
        return "index";
    }
}

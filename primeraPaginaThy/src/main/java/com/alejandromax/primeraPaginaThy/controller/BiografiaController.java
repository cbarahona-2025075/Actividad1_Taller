package com.alejandromax.primeraPaginaThy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class BiografiaController {
    @GetMapping("/biografia")
    public String mostrarBiografia(Model model){
        model.addAttribute("Nombres","Carlos Emilio");
        model.addAttribute("Apellidos","Barahona Pasán");
        model.addAttribute("Edad",17);
        model.addAttribute("códigoTécnico","IN5BM");
        model.addAttribute("Profesor","Alejandro Max");
        List<String> gustosPersonales = Arrays.asList(" Me gusta el fútbol"," Los videjouegos como Valorant o de Shooter",
                "Me gusta la programación","Me gusta leer libros de motivacion"," Me gusta hacer ejercicio ir al Gym",
                "Mi animal favorito son los gatos","Mi artista favorito es WOS","Mi equipo favorito de fútbol es el Barcelona FC");
        model.addAttribute("gustosPersonales",gustosPersonales);

        return "biografia";
    }
}

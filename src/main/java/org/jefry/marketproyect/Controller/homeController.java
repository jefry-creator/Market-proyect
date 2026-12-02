package org.jefry.marketproyect.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class homeController {

    @GetMapping("/")
    public String home(){
        return "My first API with Spring Boot";
    }

    @GetMapping("/saludo")
    public String saludo(){
        return "Hola, Buenvenido a mi API";
    }

    @GetMapping("/info")
    public String info(){
        return "Aplicacion desarrollada con Java y SpringBoot";
    }
}

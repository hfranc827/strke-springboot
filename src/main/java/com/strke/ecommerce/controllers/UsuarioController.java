package com.strke.ecommerce.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping
public class UsuarioController {

    
    @GetMapping("/")
    public String Saludo(){
        return "Hola Mundo Strke";
    }

}

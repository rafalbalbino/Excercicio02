package com.example.Exercicio02;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Identificar {

        @GetMapping("/identificar")
        public String identificar(@RequestParam String nome){

            return "Olá, " + nome + "! Você está conectado a um nó autônomo do sistema";
    }
}
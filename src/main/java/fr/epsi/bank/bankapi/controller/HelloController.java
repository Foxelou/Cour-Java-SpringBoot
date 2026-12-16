package fr.epsi.bank.bankapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HelloController {

    @GetMapping("/api/hello")
    public MessageResponse hello() {
        return new MessageResponse("Bienvenue sur l'API de la Baque Hexa");
    }

    public record MessageResponse(String message) {

    }
}

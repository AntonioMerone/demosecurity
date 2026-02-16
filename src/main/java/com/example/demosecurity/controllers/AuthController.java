package com.example.demosecurity.controllers;

import com.example.demosecurity.entities.Dipendente;
import com.example.demosecurity.exceptions.ValidationException;
import com.example.demosecurity.payloads.DipendenteDTO;
import com.example.demosecurity.payloads.LoginDTO;
import com.example.demosecurity.payloads.LoginResponseDTO;
import com.example.demosecurity.services.AuthService;
import com.example.demosecurity.services.DipendentiService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final DipendentiService dipendentiService;

    public AuthController(AuthService authService, DipendentiService dipendentiService) {
        this.authService = authService;
        this.dipendentiService = dipendentiService;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody @Valid LoginDTO body) {
        String token = authService.checkCredentialAndGenerateToken(body);
        return new LoginResponseDTO(token);
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Dipendente register(@RequestBody @Valid DipendenteDTO payload,
                               BindingResult validationResult) {

        if (validationResult.hasErrors()) {
            List<String> errors = validationResult.getFieldErrors().stream()
                    .map(err -> err.getField() + ": " + err.getDefaultMessage())
                    .toList();

            throw new ValidationException(errors);
        }

        return this.dipendentiService.saveDipendente(payload);
    }
}

package com.example.demosecurity.services;

import com.example.demosecurity.entities.Dipendente;
import com.example.demosecurity.exceptions.UnauthorizedException;
import com.example.demosecurity.payloads.LoginDTO;
import com.example.demosecurity.security.JWTTools;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final DipendentiService dipendentiService;
    private final JWTTools jwtTools;

    public AuthService(DipendentiService dipendentiService, JWTTools jwtTools) {
        this.dipendentiService = dipendentiService;
        this.jwtTools = jwtTools;
    }

    // Controllo credenziali e genero token
    public String checkCredentialAndGenerateToken(LoginDTO body) {
        Dipendente found = dipendentiService.findByEmail(body.email());

        if (found.getPassword().equals(body.password())) {
            return jwtTools.generateToken(found);
        }

        throw new UnauthorizedException("Credenziali errate");
    }
}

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
        //1 cerco l'utente tramite email
        Dipendente found = dipendentiService.findByEmail(body.email());
        //2 confronto le password;  e se è ok genero il token
        if (found.getPassword().equals(body.password())) {
            return jwtTools.generateToken(found);
        }
        // se la password è sbagliata mi da errore 401.
        throw new UnauthorizedException("Credenziali errate");
    }
}

package com.example.demosecurity.security;

import com.example.demosecurity.exceptions.UnauthorizedException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JWTCheckerFilter extends OncePerRequestFilter {

    private final JWTTools jwtTools;
    private final AntPathMatcher matcher = new AntPathMatcher();

    public JWTCheckerFilter(JWTTools jwtTools) {
        this.jwtTools = jwtTools;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        //1 leggo l'header authorization
        String authHeader = request.getHeader("Authorization");

        //2 se manca o non inizia con BEARER blocco la richiesta. (cioè il client non ha inviato il token).
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new UnauthorizedException("Metti il token nell'header Authorization (Bearer ...)");
        }

        //3 estraggo il token togliendo bearer
        String accessToken = authHeader.substring(7); // toglie "Bearer "

        //4 verifico firma e scadenza
        jwtTools.verifyToken(accessToken);
        //5 se tutto ok lascio proseguire la request al controller.
        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        // escludo tutte le rotte /auth/** dal controllo token
        // login e register devon essere accessibili senza jwt
        return matcher.match("/auth/**", request.getServletPath());
    }
}

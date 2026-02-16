package com.example.demosecurity.payloads;

import com.example.demosecurity.entities.StatoViaggio;
import jakarta.validation.constraints.NotNull;

public record StatoViaggioDTO(
        @NotNull(message = "lo stato del viaggio è obbligatorio")
        StatoViaggio statoViaggio) {}

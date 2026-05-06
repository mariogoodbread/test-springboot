package com.test2.app.features.note.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.OffsetDateTime;

public record NoteSaveDTO(

        @NotBlank(message = "Il testo è obbligatorio")
        @Size(min = 3, max = 500, message = "Il testo deve essere tra 3 e 500 caratteri")
        String text,


        @NotBlank(message = "Username obbligatorio")
        @Size(min = 3, max = 50, message = "Username deve essere tra 3 e 50 caratteri")
        String username,

        OffsetDateTime validFrom,

        OffsetDateTime validTo

) {}
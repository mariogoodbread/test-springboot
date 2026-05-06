package com.test2.app.features.note.dto;

import jakarta.validation.constraints.Size;
import java.time.OffsetDateTime;
import java.util.UUID;

public record NoteFilterDTO(

        @Size(max = 20)
        String text,

        @Size(max = 10)
        String username,

        OffsetDateTime createdFrom,
        OffsetDateTime createdTo,

        UUID externalId

) {}

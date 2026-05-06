package com.test2.app.features.note.dto;


import java.time.OffsetDateTime;

public record NoteDTO(
        Long id,
        String text,
        String username,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt,

        OffsetDateTime validFrom,

        OffsetDateTime validTo
) {}

package com.test2.app.features.note.dto;

import com.test2.app.shared.dto.PageableRequestRecord;

public record NoteSearchRequest(

        NoteFilterDTO filter,

        PageableRequestRecord pageable
) {}

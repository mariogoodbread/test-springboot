package com.test2.app.features.note.api;

import com.test2.app.features.note.dto.NoteDTO;
import com.test2.app.features.note.dto.NoteSearchRequest;
import com.test2.app.features.note.dto.NoteSaveDTO;
import com.test2.app.features.note.service.NoteService;
import com.test2.app.shared.dto.PageResponse;
import com.test2.app.shared.exception.BusinessException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService service;

    @PostMapping
    public ResponseEntity<NoteDTO> create(@RequestBody @Valid NoteSaveDTO dto) {
        NoteDTO created = service.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NoteDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping("/search")
    public ResponseEntity<PageResponse<NoteDTO>> search(
            @RequestBody @Valid NoteSearchRequest dto
    ) {
        return ResponseEntity.ok(service.search(dto.filter(), dto.pageable()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/error")
    public ResponseEntity<NoteDTO> error() throws Exception {

        throw new Exception("test");
    }

    @GetMapping("/business-exception")
    public ResponseEntity<NoteDTO> businessException()  {

        throw new BusinessException("code1", "message1", true);
    }
}
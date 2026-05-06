package com.test2.app.features.note.service;


import com.test2.app.features.note.domain.Note;
import com.test2.app.features.note.domain.NoteRepository;
import com.test2.app.features.note.domain.NoteSpecification;
import com.test2.app.features.note.dto.NoteDTO;
import com.test2.app.features.note.dto.NoteFilterDTO;
import com.test2.app.features.note.dto.NoteSearchRequest;
import com.test2.app.features.note.dto.NoteSaveDTO;
import com.test2.app.features.note.mapper.NoteMapper;
import com.test2.app.shared.dto.PageResponse;
import com.test2.app.shared.dto.PageableRequestRecord;
import com.test2.app.shared.mapper.PageMapper;
import com.test2.app.shared.mapper.PageableRequestMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class NoteService {

    private final NoteRepository repository;
    private final NoteMapper mapper;
    private final PageMapper pageMapper;
    private final PageableRequestMapper pageableRequestMapper;

    public NoteDTO save(NoteSaveDTO dto) {
        log.debug("Saving note for user: {}", dto.username());

        Note note = mapper.toEntity(dto);
        Note saved = repository.save(note);

        return mapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public NoteDTO getById(Long id) {
        log.debug("Fetching note with id: {}", id);

        Note note = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Note not found with id: " + id));

        return mapper.toDto(note);
    }

    @Transactional(readOnly = true)
    public PageResponse<NoteDTO> search(NoteFilterDTO filter, PageableRequestRecord pageableRequestRecord) {
        log.debug("Searching notes with filter: {}", filter);

        Specification<Note> spec = NoteSpecification.byFilter(filter);

        Pageable pageable = pageableRequestMapper.toPageable(pageableRequestRecord);
        Page<Note> page = repository.findAll(spec, pageable);
        return  pageMapper.map(page,mapper::toDto);
    }

    public void delete(Long id) {
        log.debug("Deleting note with id: {}", id);

        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Note not found with id: " + id);
        }

        repository.deleteById(id);
    }
}

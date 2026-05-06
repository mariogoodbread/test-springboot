package com.test2.app.features.note.domain;
import com.test2.app.features.note.dto.NoteFilterDTO;
import com.test2.app.features.note.dto.NoteSearchRequest;
import org.springframework.data.jpa.domain.Specification;

import java.time.Instant;

public class NoteSpecification {

    private NoteSpecification() {}

    public static Specification<Note> byFilter(NoteFilterDTO f) {

        Specification<Note> spec = Specification.unrestricted();
        if (f == null) return spec;

        if (f.text() != null)
            spec = spec.and(textLike(f.text()));

        if (f.username() != null)
            spec = spec.and(usernameEq(f.username()));

        if (f.createdFrom() != null)
            spec = spec.and(createdFrom(f.createdFrom()));

        if (f.createdTo() != null)
            spec = spec.and(createdTo(f.createdTo()));

        if (f.externalId() != null)
            spec = spec.and(externalIdEq(f.externalId()));

        return spec;
    }

    private static Specification<Note> textLike(String text) {
        return (root, query, cb) ->
                cb.like(
                        cb.lower(root.get(Note_.text)),
                        "%" + text.toLowerCase() + "%"
                );
    }

    private static Specification<Note> usernameEq(String username) {
        return (root, query, cb) ->
                cb.equal(root.get(Note_.username), username);
    }

    private static Specification<Note> createdFrom(java.time.OffsetDateTime from) {
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(root.get(Note_.createdAt), Instant.from(from));
    }

    private static Specification<Note> createdTo(java.time.OffsetDateTime to) {
        return (root, query, cb) ->
                cb.lessThanOrEqualTo(root.get(Note_.createdAt), Instant.from(to));
    }

    private static Specification<Note> externalIdEq(java.util.UUID id) {
        return (root, query, cb) ->
                cb.equal(root.get(Note_.externalId), id);
    }
}
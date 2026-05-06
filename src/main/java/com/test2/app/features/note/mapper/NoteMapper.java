package com.test2.app.features.note.mapper;

import com.test2.app.features.note.domain.Note;
import com.test2.app.features.note.dto.NoteDTO;
import com.test2.app.features.note.dto.NoteSaveDTO;
import com.test2.app.shared.mapper.TimeMapper;
import org.mapstruct.Mapper;
import java.util.List;


@Mapper(componentModel = "spring", uses = {TimeMapper.class})
public interface NoteMapper {

    NoteDTO toDto(Note entity);

    Note toEntity(NoteSaveDTO dto);

    List<NoteDTO> toDtoList(List<Note> entities);
}

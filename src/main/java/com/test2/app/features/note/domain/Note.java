package com.test2.app.features.note.domain;

import com.test2.app.shared.persistence.BaseEntityId;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Entity
@Getter
@NoArgsConstructor()
@Setter
public class Note extends BaseEntityId {

    @Column(nullable = false, length = 2000)
    private String text;

    @Column(nullable = false, length = 100)
    private String username;

    @Column()
    private LocalDateTime validFrom;

    @Column()
    private OffsetDateTime validTo;

}
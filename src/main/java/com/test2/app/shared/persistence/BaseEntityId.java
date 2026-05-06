package com.test2.app.shared.persistence;

import jakarta.persistence.*;

import java.util.UUID;

import lombok.Getter;

@MappedSuperclass
@EntityListeners(org.springframework.data.jpa.domain.support.AuditingEntityListener.class)
public abstract class BaseEntityId extends BaseEntity{

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        if (getClass() != o.getClass()) return false;

        BaseEntityId that = (BaseEntityId) o;

        return externalId != null && externalId.equals(that.externalId);
    }

    @Override
    public final int hashCode() {
        return externalId.hashCode();
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long id;


    // 🌍 BUSINESS ID (API / integration)
    @Column(nullable = false, updatable = false, unique = true)
    @Getter
    private UUID externalId = UUID.randomUUID();

    @Version
    @Getter
    private Long version;

}

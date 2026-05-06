package com.test2.app.shared.mapper;

import java.time.*;

public class TimeMapper {

    public static Instant toInstant(OffsetDateTime dt) {
        return dt != null ? dt.toInstant() : null;
    }

    public static LocalDateTime toLocalDateTime(OffsetDateTime dt) {
        return dt != null
                ? dt.atZoneSameInstant(ZoneId.of("Europe/Rome")).toLocalDateTime()
                : null;
    }
    public static OffsetDateTime toOffset(Instant i) {
        return i != null ? i.atOffset(ZoneOffset.UTC) : null;
    }

    public static OffsetDateTime toOffset(LocalDateTime i) {
        return i != null
                ? i.atZone(ZoneId.of("Europe/Rome")).toOffsetDateTime()
                : null;
    }


}

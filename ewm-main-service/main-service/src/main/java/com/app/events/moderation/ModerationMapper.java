package com.app.events.moderation;

import com.app.events.dto.moderation.ModerationCommentShortDto;

import static com.app.common.Constance.FORMATTER;

public class ModerationMapper {
    public static ModerationCommentShortDto moderationCommentShortDto(ModerationComment mc) {
        ModerationCommentShortDto dto = new ModerationCommentShortDto();
        dto.setId(mc.getId());
        dto.setCommentText(mc.getCommentText());
        dto.setCreatedOn(mc.getCreatedOn().format(FORMATTER));
        return dto;
    }
}

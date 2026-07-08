package com.app.events.dto.moderation;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ModerationCommentShortDto {
    private Long id;
    private String commentText;
    private String createdOn;
}


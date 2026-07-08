package com.app.events.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.app.categories.CategoryDto;
import com.app.events.Location;
import com.app.events.dto.moderation.ModerationCommentShortDto;
import com.app.user.UserShortDto;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class EventFullDto {
    private Long id;
    private String annotation;
    private CategoryDto category;
    private Long confirmedRequests;
    private String createdOn;
    private String description;
    private String eventDate;
    private UserShortDto initiator;
    private Location location;
    private Boolean paid;
    private Integer participantLimit;
    private String publishedOn;
    private Boolean requestModeration;
    private String state;
    private String title;
    private Long views;
    private Long rating;
    private ModerationCommentShortDto lastModerationCommentDto;
}

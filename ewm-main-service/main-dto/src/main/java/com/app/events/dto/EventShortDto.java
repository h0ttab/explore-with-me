package com.app.events.dto;

import com.app.categories.CategoryDto;
import com.app.user.UserShortDto;
import lombok.Data;

@Data
public class EventShortDto {
    private Long id;
    private String annotation;
    private CategoryDto category;
    private Long confirmedRequests;
    private String eventDate;
    private UserShortDto initiator;
    private Boolean paid;
    private String title;
    private Long views;
    private Long rating;
}

package com.app.request;

import lombok.Builder;
import lombok.Data;
import com.app.events.EventState;

@Builder
@Data
public class ParticipationRequestDto {
    private String created;
    private Long event;
    private Long id;
    private Long requester;
    private EventState status;
}

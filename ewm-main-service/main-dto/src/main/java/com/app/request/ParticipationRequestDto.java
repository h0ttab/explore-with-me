package com.app.request;

import com.app.events.EventState;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ParticipationRequestDto {
    private String created;
    private Long event;
    private Long id;
    private Long requester;
    private EventState status;
}

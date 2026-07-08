package com.app.request;

import java.util.List;

import com.app.events.EventState;
import lombok.Data;

@Data
public class EventRequestStatusUpdateRequest {
    private List<Long> requestIds;
    private EventState status;
}


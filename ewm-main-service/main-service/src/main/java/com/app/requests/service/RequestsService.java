package com.app.requests.service;

import com.app.request.EventRequestStatusUpdateRequest;
import com.app.request.EventRequestStatusUpdateResult;
import com.app.request.ParticipationRequestDto;

import java.util.List;

public interface RequestsService {
    EventRequestStatusUpdateResult updateRequestStatuses(
            Long userId, Long eventId, EventRequestStatusUpdateRequest request);

    List<ParticipationRequestDto> getEventRequests(Long userId, Long eventId);
}

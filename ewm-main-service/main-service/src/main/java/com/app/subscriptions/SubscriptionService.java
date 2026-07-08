package com.app.subscriptions;

import java.util.List;

import com.app.events.dto.EventShortDto;

public interface SubscriptionService {

    void subscribe(Long userId, Long publisherId);

    void unsubscribe(Long userId, Long publisherId);

    List<EventShortDto> getActualEventsFromSubscriptions(Long userId, int from, int size);
}

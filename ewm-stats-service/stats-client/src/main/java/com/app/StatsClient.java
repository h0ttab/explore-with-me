package com.app;

import java.time.LocalDateTime;
import java.util.List;

import com.app.dto.EndpointHit;
import com.app.dto.ViewStats;

public interface StatsClient {
    void hit(EndpointHit hit);

    List<ViewStats> getStats(LocalDateTime start, LocalDateTime end, List<String> uris, Boolean unique);
}

package com.emircancolak.agvtraffic.model;

import java.time.LocalDateTime;

public class TrafficEvent {

    private final long id;

    private final LocalDateTime timestamp;

    private final long agvId;
    private final String agvName;

    private final String decision;

    private final double wayPointX;
    private final double wayPointY;

    private final String reason;

    public TrafficEvent(long id, LocalDateTime timestamp, long agvId, String agvName, String decision, double wayPointX, double wayPointY, String reason) {
        this.id = id;
        this.timestamp = timestamp;
        this.agvId = agvId;
        this.agvName = agvName;
        this.decision = decision;
        this.wayPointX = wayPointX;
        this.wayPointY = wayPointY;
        this.reason = reason;
    }

    public long getId() {
        return id;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public long getAgvId() {
        return agvId;
    }

    public String getAgvName() {
        return agvName;
    }

    public String getDecision() {
        return decision;
    }

    public double getWayPointX() {
        return wayPointX;
    }

    public double getWayPointY() {
        return wayPointY;
    }

    public String getReason() {
        return reason;
    }
}

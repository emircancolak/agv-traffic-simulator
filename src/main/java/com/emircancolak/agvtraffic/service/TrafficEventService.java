package com.emircancolak.agvtraffic.service;

import com.emircancolak.agvtraffic.model.Agv;
import com.emircancolak.agvtraffic.model.TrafficEvent;
import com.emircancolak.agvtraffic.model.Waypoint;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

@Service
public class TrafficEventService {

    private final List<TrafficEvent> events = new ArrayList<>();

    private long nextEvenId = 1;

    public void recordEvent(
            Agv agv,
            String decision,
            Waypoint waypoint,
            String reason
    ){
        TrafficEvent event = new TrafficEvent(
                nextEvenId++,
                LocalDateTime.now(),
                agv.getId(),
                agv.getName(),
                decision,
                waypoint.getX(),
                waypoint.getY(),
                reason
        );
        events.add(event);
    }

    public List<TrafficEvent> getAllEvents(){
        return events;
    }

}

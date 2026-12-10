package com.emircancolak.agvtraffic.service;

import com.emircancolak.agvtraffic.model.Agv;
import com.emircancolak.agvtraffic.model.TrafficEvent;
import com.emircancolak.agvtraffic.model.Waypoint;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

import java.util.Locale; // YENİ: Türkçe/İngilizce karakterlerde büyük-küçük harf duyarsız arama için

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

    public List<TrafficEvent> searchEvents(Long agvId, String decision, String keyword){

        String normalizedDecision =
                (decision==null || decision.isBlank()) ? null : decision.trim();

        String normalizedKeyword =
                (keyword==null || keyword.isBlank())
                 ? null : keyword.trim().toLowerCase(Locale.ROOT);

        List<TrafficEvent> results = new ArrayList<>();

        for(TrafficEvent event : events){
            boolean matchesAgv =
                    agvId == null || event.getAgvId() == agvId;

            boolean matchesDecision =
                    normalizedDecision == null || event.getDecision().equalsIgnoreCase(normalizedDecision);

            boolean matchesKeyword =
                    normalizedKeyword==null || event.getAgvName().toLowerCase(Locale.ROOT)
                            .contains(normalizedKeyword)
                    || event.getReason().toLowerCase(Locale.ROOT)
                            .contains(normalizedKeyword);

            if(matchesAgv && matchesDecision && matchesKeyword){
                results.add(event);
            }
        }

        return results;
    }

}

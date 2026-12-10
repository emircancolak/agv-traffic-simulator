package com.emircancolak.agvtraffic.rest;

import com.emircancolak.agvtraffic.model.TrafficEvent;
import com.emircancolak.agvtraffic.service.TrafficEventService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam; // YENİ: URL'deki filtre değerlerini okumak için
import java.util.List;

@RestController
@RequestMapping("/api/traffic-events")
public class TrafficEventRestController {

    private final TrafficEventService trafficEventService;

    public TrafficEventRestController(TrafficEventService trafficEventService){
        this.trafficEventService= trafficEventService;
    }

    @GetMapping
    public List<TrafficEvent> searchEvents(
            @RequestParam(required = false) Long agvId,
            @RequestParam(required = false) String decision,
            @RequestParam(required = false) String keyword
    ){
        return trafficEventService.searchEvents(agvId,decision,keyword);
    }


}

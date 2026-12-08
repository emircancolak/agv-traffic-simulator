package com.emircancolak.agvtraffic.service;

import com.emircancolak.agvtraffic.model.Agv;
import com.emircancolak.agvtraffic.model.Waypoint;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgvService {

    private final List<Agv> agvs = List.of(
            new Agv(1L, "AGV-01", 80, 100, 1.2, 90,
                    List.of(new Waypoint(150,100),new Waypoint(180,100))),
            new Agv(2L, "AGV-02", 250, 100, 0.9, 65,
                    List.of(new Waypoint(150,100),new Waypoint(150,30)))
    );

    public List<Agv> getAllAgvs() {
        return agvs;
    }

    public void advanceOneSecond(){
        for(Agv agv:agvs){
            agv.advanceOneSecond();
        }
    }

}

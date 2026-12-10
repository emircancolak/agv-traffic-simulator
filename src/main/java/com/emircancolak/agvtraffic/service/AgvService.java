package com.emircancolak.agvtraffic.service;

import com.emircancolak.agvtraffic.model.Agv;
import com.emircancolak.agvtraffic.model.AgvStatus;
import com.emircancolak.agvtraffic.model.Waypoint;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgvService {

    private static final double POSITION_TOLERANCE = 0.000001;

    private final TrafficEventService trafficEventService;

    private final List<Agv> agvs = List.of(
            new Agv(
                    1L,
                    "AGV-01",
                    138,
                    100,
                    1.2,
                    90,
                    List.of(
                            new Waypoint(150, 100),
                            new Waypoint(180, 100)
                    )
            ),
            new Agv(
                    2L,
                    "AGV-02",
                    150,
                    91,
                    0.9,
                    65,
                    List.of(
                            new Waypoint(150, 100),
                            new Waypoint(150, 130)
                    )
            )
    );

    public AgvService(TrafficEventService trafficEventService){
        this.trafficEventService = trafficEventService;
    }


    public List<Agv> getAllAgvs() {
        return agvs;
    }

    public void advanceOneSecond(){
        for(Agv agv:agvs){
            if(agv.isRouteComplete()){
                agv.setStatus(AgvStatus.ARRIVED);
                continue;
            }

            Waypoint nextWaypoint = agv.getNextWaypoint();
            boolean wasWaiting = agv.getStatus() == AgvStatus.WAITING;


            if(isOccupiedByAnotherAgv(agv,nextWaypoint)){
                agv.setStatus(AgvStatus.WAITING);

                if(!wasWaiting){
                    trafficEventService.recordEvent(
                            agv,
                            "WAITING",
                            nextWaypoint,
                            "Rota noktası başka bir AGV tarafından kullanılıyor."
                    );
                }

            }else{
                agv.advanceOneSecond();
                if(wasWaiting){
                    trafficEventService.recordEvent(
                            agv,
                            "RESUMED",
                            nextWaypoint,
                            "AGV beklemeyi bıraktı ve hareket etmeye devam ediyor."
                    );
                }
            }
        }
    }
    public boolean isOccupiedByAnotherAgv(Agv currentAgv,Waypoint waypoint){

        for(Agv otherAgv : agvs){
            if(otherAgv.getId() == currentAgv.getId()){
                continue;
            }

            boolean sameX = Math.abs(otherAgv.getX() - waypoint.getX() ) < POSITION_TOLERANCE;

            boolean sameY = Math.abs(otherAgv.getY() - waypoint.getY()  ) < POSITION_TOLERANCE;

            if(sameX && sameY){
                return true;
            }
        }
        return false;
    }
}

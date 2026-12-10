package com.emircancolak.agvtraffic.model;

import java.util.List;

public class Agv {

    private final long id;
    private final String name;
    private double x;
    private double y;
    private final double speedMetersPerSecond;
    private int batteryPercent;

    private  final List<Waypoint> route;
    private int currentWaypointIndex;
    private AgvStatus status;

    public Agv(long id, String name, double x, double y, double speedMetersPerSecond, int batteryPercent,List<Waypoint> route) {
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
        this.speedMetersPerSecond = speedMetersPerSecond;
        this.batteryPercent = batteryPercent;
        this.route=route;
        this.currentWaypointIndex=0;
        this.status=AgvStatus.MOVING;
    }

    public long getId() {
        return id;
    }

    public String getName(){
        return name;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getSpeedMetersPerSecond() {
        return speedMetersPerSecond;
    }

    public int getBatteryPercent() {
        return batteryPercent;
    }

    public AgvStatus getStatus(){
        return status;
    }

    public Waypoint getNextWaypoint(){

        if(isRouteComplete()){
            return null;
        }
        return route.get(currentWaypointIndex);
    }

    public void moveTo(double x, double y){
        this.x = x;
        this.y = y;
    }
    public void setBatteryPercent(int batteryPercent){
         this.batteryPercent=batteryPercent;
    }
    public List<Waypoint> getRoute(){
        return route;
    }

    public int getCurrentWaypointIndex(){
        return currentWaypointIndex;
    }

    public boolean isRouteComplete(){
        return currentWaypointIndex >= route.size();
    }

    public void setStatus(AgvStatus status){
        this.status=status;
    }


    public void advanceOneSecond(){

        if(isRouteComplete()){
            status=AgvStatus.ARRIVED;
            return;
        }
        status=AgvStatus.MOVING;

        double remainingDistance = speedMetersPerSecond;

        while(remainingDistance >0 && !isRouteComplete()){
            Waypoint target = route.get(currentWaypointIndex);

            double dx = target.getX() - x;
            double dy = target.getY() - y;
            double distanceToTarget = Math.hypot(dx, dy);

            if(distanceToTarget == 0){
                currentWaypointIndex++;
                continue;
            }

            if(remainingDistance >= distanceToTarget){
                moveTo(target.getX(),target.getY());
                remainingDistance -= distanceToTarget;
                currentWaypointIndex++;
            }else{
                double fraction = remainingDistance / distanceToTarget;

                double nextX = x + dx * fraction;
                double nextY = y + dy * fraction;

                moveTo(nextX,nextY);
                remainingDistance=0;
            }
        }
        if(isRouteComplete()) {
            status = AgvStatus.ARRIVED;
        }
    }
}

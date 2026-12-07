package com.emircancolak.agvtraffic.model;

public class Agv {

    private final long id;
    private final String name;
    private double x;
    private double y;
    private final double speedMetersPerSecond;
    private int batteryPercent;

    public Agv(long id, String name, double x, double y, double speedMetersPerSecond, int batteryPercent) {
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
        this.speedMetersPerSecond = speedMetersPerSecond;
        this.batteryPercent = batteryPercent;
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

    public void moveTo(double x, double y){
        this.x = x;
        this.y = y;
    }
    public void setBatteryPercent(int batteryPercent){
         this.batteryPercent=batteryPercent;
    }


}

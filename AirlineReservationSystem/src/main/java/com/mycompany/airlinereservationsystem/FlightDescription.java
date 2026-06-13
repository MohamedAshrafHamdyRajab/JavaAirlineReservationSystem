package com.mycompany.airlinereservationsystem;

public class FlightDescription {
    
    private String from;
    private String to;
    private String departureTime;
    private String arrivalTime;
    private int capacity = 0;
    
    public FlightDescription()
    {
    
    }
    public FlightDescription(String from, String to, String departureTime, String arrivalTime,int capacity) 
    {
        this.from = from;
        this.to = to;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.capacity = capacity;
    }

    public void setFrom(String from) {
        this.from = from;
    }
    public void setTo(String to) {
        this.to = to;
    }
    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }
    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getFrom() {
        return from;
    }
    public String getTo() {
        return to;
    }
    public String getDepartureTime() {
        return departureTime;
    }
    public String getArrivalTime() {
        return arrivalTime;
    }
    public int getCapacity() {
        return capacity;
    }
}
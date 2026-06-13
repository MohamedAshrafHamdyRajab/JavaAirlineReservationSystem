package com.mycompany.airlinereservationsystem;

public class ScheduledFlight {
    
    private String date;
    private FlightDescription flightDescreption;

    public ScheduledFlight() 
    {
    
    }
    public ScheduledFlight(String date , String from, String to, String departureTime, String arrivalTime , int capacity) 
    {
        this.date = date;
        this.flightDescreption = new FlightDescription(from , to , departureTime , arrivalTime,capacity);
    }

    public void setDate(String date) 
    {
        this.date = date;
    }
    public void setFromTo(String from , String to) 
    {
        this.flightDescreption.setFrom(from);
        this.flightDescreption.setTo(to);
    }
    public void setDepartureArrival(String departureTime , String arrivalTime)
    {
        this.flightDescreption.setDepartureTime(departureTime);
        this.flightDescreption.setArrivalTime(arrivalTime);
    }
    public void setCapacity( int capacity)
    {
        this.flightDescreption.setCapacity(capacity);
    }
            
    public String getDate() 
    {
        return date;
    }
    public String getFrom() {
        return this.flightDescreption.getFrom();
    }
    public String getTo() {
        return this.flightDescreption.getTo();
    }
    public String getDepartureTime() {
        return this.flightDescreption.getDepartureTime();
    }
    public String getArrivalTime() {
        return this.flightDescreption.getArrivalTime();
    }
    public int getCapacity() {
        return this.flightDescreption.getCapacity();
    }   
}
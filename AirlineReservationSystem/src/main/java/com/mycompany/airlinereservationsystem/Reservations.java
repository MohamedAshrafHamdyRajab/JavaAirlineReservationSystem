package com.mycompany.airlinereservationsystem;

public class Reservations {

    private String ticketNumber;
    private int seatNumber;
    private String classNumer;
    private Passenger passenger;
    private ScheduledFlight scheduledFlight;
    
    public Reservations()
    {
        this.seatNumber = 0;
        this.classNumer = " ";
        this.ticketNumber = "";
        int number = this.passenger.getNumber();
        this.passenger.setNumber(number++);
        this.scheduledFlight.setCapacity(number);
    }
    public Reservations(String ticketNumber , int seatNumber , String classNumber , String name , String address , String date , String from, String to, String departureTime, String arrivalTime , int capacity)
    {
        this.ticketNumber = ticketNumber;
        this.seatNumber = seatNumber;
        this.classNumer = classNumber;
        this.passenger = new Passenger(name,address);
        this.scheduledFlight = new ScheduledFlight(date,from,to,departureTime,arrivalTime,capacity);
    }

//    set seatNumber , ticketNumber , the user can't change it and we don't need to change it .
    public void setClassNumber(String classNumber)
    {
        this.classNumer = classNumber;
    }
    public void setName(String name) 
    {
        this.passenger.setName(name);
    }
    public void setNumber(int flightNumber)
    {
        this.passenger.setNumber(flightNumber);
    }
    public void setAddress(String address)
    {
        this.passenger.setAddress(address);
    }
    public void setDate(String date)
    {
        this.scheduledFlight.setDate(date);
    }
    public void setFromTo(String from , String to)
    {
        this.scheduledFlight.setFromTo(from, to);
    }
    public void setDepartureArrival(String departure , String arrival)
    {
        this.scheduledFlight.setDepartureArrival(departure, arrival);
    }
    public void setCapacity(int capacity) 
    {
        this.scheduledFlight.setCapacity(capacity);
    }

    public String getTicketNumber()
    {
        return this.ticketNumber;
    }
    public int getSeatNumber()
    {
        return this.seatNumber;
    }
    public String getClassNumber()
    {
        return this.classNumer;
    }
    public String getName()
    {
        return this.passenger.getName();
    }
    public String getDate()
    {
        return this.scheduledFlight.getDate();
    }
    
    public void getHeading()
    {
        System.out.println("\n-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("|  %-15s|  %-13s|  %-16s|  %-19s|  %-13s|  %-16s|   %-10s|  %-16s|  %-14s|  %-16s|%n","ticket number","seat number","passenger name","passenger address","flight date","departure from","land on","departure time","arrival time","flight capacity");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");        
    }
    public void getReservation() 
    {
        System.out.printf("|  %-15s|  %-13s|  %-16s|  %-19s|  %-13s|  %-16s|   %-10s|  %-16s|  %-14s|  %-16s|%n",this.getTicketNumber(),this.getSeatNumber()+this.getClassNumber(),this.passenger.getName(),this.passenger.getAddress(),this.scheduledFlight.getDate(),this.scheduledFlight.getFrom(),this.scheduledFlight.getTo(),this.scheduledFlight.getDepartureTime(),this.scheduledFlight.getArrivalTime(),this.scheduledFlight.getCapacity());
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");        
    }
}
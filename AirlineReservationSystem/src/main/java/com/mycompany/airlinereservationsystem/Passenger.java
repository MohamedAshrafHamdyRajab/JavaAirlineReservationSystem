package com.mycompany.airlinereservationsystem;

public class Passenger {
    
    private int number;
    private Person person;
    
    public Passenger()
    {
    
    }
    public Passenger(String name , String address)
    {
        this.number = number;
        this.person = new Person(name , address);
    }

    public void setNumber(int number) 
    {
        this.number = number;
    }
    public void setName(String name) 
    {
        this.person.setName(name);
    }
    public void setAddress(String address)
    {
        this.person.setAddress(address);
    }

    public int getNumber() 
    {
        return number;
    }
    public String getName() 
    {
        return this.person.getName();
    }
    public String getAddress()
    {
        return this.person.getAddress();
    }    
}
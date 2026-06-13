package com.mycompany.airlinereservationsystem;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Airports {

    private static Random random = new Random();
    private static int upperSeatsNumber = 180;
    private static ArrayList <Integer> usedSeatsNumbersArray = new ArrayList();
    private static ArrayList <Reservations> reservationsList = new ArrayList();
    
//        this methode to display reservations
    public static void reservationsDisplay(Scanner input)
    {
        if(reservationsList.isEmpty())
            System.out.println("\nsorry , there is no reservations");
        else
        {
            for(int i = 0 ; i < 1 ; i++)
                reservationsList.get(i).getHeading();
            for(int i = 0 ; i < reservationsList.size() ; i++)
                reservationsList.get(i).getReservation();
        }
    }

//    this methode to to generate a random seat number
    public static int seatNumberGenerator()
    {        
        int seatNumber = random.nextInt(upperSeatsNumber);        
        for(int array : usedSeatsNumbersArray)
            if(array == seatNumber)
                seatNumber++;
        usedSeatsNumbersArray.add(seatNumber);
        return seatNumber;
    }
    
//    this methode to generate a random ticket number
    public static String ticketNumberGenerator()
    {
        int digit1 = random.nextInt(200);
        int digit2 = random.nextInt(300);
        int digit3 = random.nextInt(400);
        int digit4 = random.nextInt(500);
        String digitOne = Integer.toString(digit1);
        String digitTwo = Integer.toString(digit2);
        String digitThree = Integer.toString(digit3);
        String digitFour = Integer.toString(digit4);
        String ticketNumber = digitOne + digitTwo + digitThree + digitFour;
        return ticketNumber;
    }
    
//    this methode to generate a random capacity number
    public static int CapacityGenerator()
    {
        int capacity = random.nextInt(upperSeatsNumber);
        if(capacity < 50)
            capacity = capacity + 60;
        return capacity;
    }
    
//    this methode to generate a random time for departure and arrival
    public static String timeGenerator()
    {
        int hours = random.nextInt(11) + 1;
        int minutes1 = random.nextInt(6);
        int minutes2 = random.nextInt(10);
        String hoursS = Integer.toString(hours);
        String minutes1S = Integer.toString(minutes1);
        String minutes2S = Integer.toString(minutes2);
        
        return hours + ":" + minutes1 + minutes2;        
    }
    
//    this methode to add a new reservation
    public static void reservationAdd(Scanner input)
    {
        System.out.println("\nplease enter the number of the tickets you want to reserve");
        int ticketsNumber = input.nextInt();
        for(int i = 0 ; i < ticketsNumber ; i++)
        {
            System.out.println("\nplease enter the class you want to travel on it");
            String classNumber = input.next().toLowerCase().toUpperCase();
            System.out.println("\nplease enter your name");
            String name = input.next();
            System.out.println("\nplease enter your adress");
            String address = input.next();
            System.out.println("\nplease enter your flight date");
            String date = input.next();
            System.out.println("\nplease enter the country you will travel from it");
            String from = input.next();
            System.out.println("\nplease enter the country you will travel to it");
            String to = input.next();
            int seatNumber = seatNumberGenerator();
            String ticketNumber = ticketNumberGenerator();
            int capacity = CapacityGenerator();
            String departureTime = timeGenerator();
            String arrivalTime = timeGenerator();
            Reservations reservation = new Reservations(ticketNumber,seatNumber,classNumber,name,address,date,from,to,departureTime,arrivalTime,capacity);
            Airports.reservationsList.add(reservation);
        }
    }

//    this methode to update an reservations
    public static void reservationUpdate(Scanner input)
    {
        boolean forEver = true;
        while(forEver)
        {
            System.out.println("\nTHE UPDATE LIST");
            System.out.println("==============================================");
            System.out.println("1- to update the class of the flight press : 1");
            System.out.println("2- to update the name press : 2");
            System.out.println("3- to update the address press : 3");
            System.out.println("4- to update the date of the flight press : 4");
            System.out.println("5- to update your country or the destination press : 5");
            System.out.println("6- to return to the previous list press : 6");
            System.out.println("7- to exit the program press : 7");
            System.out.println("==============================================");
            int choice = input.nextInt();
            if(choice == 6)
            {
                forEver = false;
                break;
            }            
            else if(choice == 7)
                    System.exit(0);
            System.out.println("\nplease enter the your ticket number");
            String ticketNumber = input.next();
            boolean logic = false;
            for(int i = 0 ; i < reservationsList.size() ; i++)
            {
                if(reservationsList.get(i).getTicketNumber().equals(ticketNumber))
                {
                    logic = true;
                    switch(choice)
                    {
                        case 1:
                            System.out.println("\nplease enter the number of flight you want to update with");
                            String classNumber = input.next().toUpperCase();
                            reservationsList.get(i).setClassNumber(classNumber);
                            break;
                        case 2:
                            System.out.println("\nplease enter the name you want to update with");
                            String updateName = input.next();
                            reservationsList.get(i).setName(updateName);
                            break;
                        case 3:
                            System.out.println("\nplease enter the address you want to update with");
                            String updateAddress = input.next();
                            reservationsList.get(i).setAddress(updateAddress);
                            break;
                        case 4:
                            System.out.println("\nplease enter the date you want to update with");
                            String updateDate = input.next();
                            reservationsList.get(i).setDate(updateDate);
                            break;
                        case 5:
                            System.out.println("\nplease enter the country you travel from");
                            String updateFrom = input.next();
                            System.out.println("\nplease enter the country you travel to");
                            String updateTo = input.next();
                            reservationsList.get(i).setFromTo(updateFrom,updateTo);
                            break;
                        default:
                            System.out.println("\nplease enter a valid choice");
                    }
                }
            }
            if(logic == false)
                System.out.println("\nthere is no ticket with this number");
        }
    }
    
//    this methode to delete an reservation
    public static void reservationDelete(Scanner input)
    {
        boolean logic = false;
        if(reservationsList.isEmpty())
            System.out.println("\nsorry , there is no reservation yet");
        else
        {            
            System.out.println("\nplease enter the your ticket number");
            String ticketNumber = input.next();
            for(int i = 0 ; i < reservationsList.size() ; i++)
            {
                if(reservationsList.get(i).getTicketNumber().equals(ticketNumber))
                {
                    logic = true;
                    reservationsList.remove(i);
                }
            }
            if(logic == false)
                System.out.println("\nsorry , there is no ticket with this number");
        }
    }
    
//    this methode to search for reservation
    public static void reservationSearch(Scanner input)
    {
        if(reservationsList.isEmpty())
            System.out.println("\nsorry , there is no reservations yet");
        else
        {
            boolean logic = false;
            boolean heading = false;
            System.out.println("\nplease enter your ticket number");
            String ticketNumber = input.next();
            reservationsList.get(0).getHeading();
            for(int i = 0 ; i < reservationsList.size() ; i++)
            {
                if(reservationsList.get(i).getTicketNumber().equals(ticketNumber))
                {
                    logic = true;
                    reservationsList.get(i).getReservation();
                }
                    
            }
            if(logic == false)
                System.out.println("\nsorry , there is no ticket with this number");
        }
    }
    
//    this methode to handle the output for the user
    public static void handle(Scanner input)
    {
        boolean forEver = true;
        while(forEver)
        {
            System.out.println("\nTHE MAIN LIST");
            System.out.println("==============================================");
            System.out.println("1- to display all the tickets press : 1");
            System.out.println("2- to add new reservation press : 2");
            System.out.println("3- to update an reservation press : 3");
            System.out.println("4- to search about an reservation press : 4");
            System.out.println("5- to delete an reservation press : 5");
            System.out.println("6- to exit from the program press : 6");
            System.out.println("==============================================");
            int choice = input.nextInt();
            switch(choice)
            {
                case 1: 
                    reservationsDisplay(input);
                    break;
                case 2: 
                    reservationAdd(input);
                    break;
                case 3:
                    reservationUpdate(input);
                    break;
                case 4:
                    reservationSearch(input);
                    break;
                case 5:
                    reservationDelete(input);
                    break;
                case 6:
                    System.exit(0);
                    break;
                default:
                    System.out.println("\nplease enter a valid choice");
            }
        }
    }
}
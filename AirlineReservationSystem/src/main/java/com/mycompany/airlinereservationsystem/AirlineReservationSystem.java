package com.mycompany.airlinereservationsystem;

import java.util.Random;
import java.util.Scanner;

public class AirlineReservationSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Airports.handle(input);
    }
}
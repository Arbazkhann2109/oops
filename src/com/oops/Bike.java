package com.oops;

public class Bike extends Vehical {

    int seat =2;
    boolean hasAC = false;

    @Override
    void displayDetails() {
        System.out.println("Bike " +brand +" seat: 2 ");
    }
}

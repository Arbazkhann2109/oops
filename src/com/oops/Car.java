package com.oops;

public class Car extends Vehical {

    int seat = 4;
    boolean hasAC = true;

    @Override
    void displayDetails() {
        System.out.println("Car " + brand + " Ac : yes " );
    }
}

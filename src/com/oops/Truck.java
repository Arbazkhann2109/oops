package com.oops;

public class Truck extends  Vehical{

    int loadCapacity;

    @Override
    void displayDetails() {
        System.out.println("truck "+brand+" loading capatiy :" + loadCapacity );
    }
}

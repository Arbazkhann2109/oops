package com.oops;

public class Booking {

    Customer customer;
    Vehical vehical;
    int days;

    void showDetails() {
        System.out.println(customer + " Car " + vehical);
    }


    Double generatBill(){
        return vehical.calculateRent(days);
    }

}

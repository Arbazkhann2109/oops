package com.oops;

public class Runner {

    public static  void main(String args[]){

       Car car = new Car();
       car.vehicalNumber ="MP04-1234";
       car.brand="Honda";
       car.rentPerDay = 1000;

       Bike bike = new Bike();
       bike.vehicalNumber ="MP04-5678";
       bike.brand="yamaha";
       bike.rentPerDay=500;

       Truck truck = new Truck();
       truck.vehicalNumber="MP04-9999";
       truck.brand="Tata";
       truck.rentPerDay=2000;
       truck.loadCapacity=5000; //in kilogram



    car.displayDetails();
        System.out.println("Car rent of 3 days : " +car.calculateRent(3) );


    bike.displayDetails();
    System.out.println("Bike rent for 7 days: " +bike.calculateRent(7));

    truck.displayDetails();



    }
}

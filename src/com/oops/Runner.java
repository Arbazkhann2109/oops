package com.oops;

public class Runner {

    public static  void main(String args[]){

       Car car1 = new Car();
       car1.vehicalNumber ="MP04-1234";
       car1.brand="Honda";
       car1.rentPerDay = 1000;


       Customer customer1 = new Customer();
       customer1.name = "Arbaz";

       Booking booking = new Booking();
       booking.vehical = car1;
       booking.customer = customer1;
       booking.days = 6;


       booking.showDetails();
        System.out.println("Bill:"+ booking.generatBill());





//       Bike bike = new Bike();
//       bike.vehicalNumber ="MP04-5678";
//       bike.brand="yamaha";
//       bike.rentPerDay=500;

//       Truck truck = new Truck();
//       truck.vehicalNumber="MP04-9999";
//       truck.brand="Tata";
//       truck.rentPerDay=2000;
//       truck.loadCapacity=5000; //in kilogram



//    car.displayDetails();
//        System.out.println("Car rent of 3 days : " +car.calculateRent(3) );
//
//
//    bike.displayDetails();
//
//    double rent = bike.calculateRent(6);
//        System.out.println("total rent: " + rent );
//
//    truck.displayDetails();






    }
}

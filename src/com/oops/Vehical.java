package com.oops;

import java.util.*;

public class Vehical {

  public String vehicalNumber;

  String brand;

  double rentPerDay;

  void displayDetails(){

      System.out.println( vehicalNumber+" "+ brand +" "+ rentPerDay );

  }

  double calculateRent(int days){
      return rentPerDay *days;
  }

}

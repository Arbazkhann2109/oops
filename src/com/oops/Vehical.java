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
      double total= rentPerDay *days;

      if(total>5000){
          total = total*0.9; //10% discount

      }
      return total;
  }


}

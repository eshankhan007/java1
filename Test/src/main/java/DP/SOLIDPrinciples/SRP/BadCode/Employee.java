package DP.SOLIDPrinciples.SRP.BadCode;

import java.util.Date;

public class Employee{
  private String employeeId;
  private String name;
  private String address;
  private Date dateOfJoining;

  public boolean isPromotionDueThisYear(){
    //promotion logic implementation
      return false;
  }
  public Double calcIncomeTaxForCurrentYear(){
      Double taxCalc = 0.0;
      //income tax logic implementation
      return 0.0;
  }
  //Getters & Setters for all the private attributes
}

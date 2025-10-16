package com.AutoMobile_Management_System;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Vehicle_Factory 
{
	Scanner sc=new Scanner(System.in);
	List<Vehicle> list=new ArrayList<Vehicle>();
	
		

	
	public boolean login()
	{
	System.out.println("enter the 10 digit mobile number...");
	long mobileNumber=sc.nextLong();
	boolean status=false;
	if(mobileNumber>6000000000l&&mobileNumber<9999999999l)
	{
		int generateOTP=generateOTP();
		System.out.println("your otp is:"+generateOTP);
		System.out.println("Enter the OTP");
		int enteredotp=sc.nextInt();
		if(enteredotp==generateOTP)
		{
			System.out.println("login successfull..👍👍👍👍");
			status=true;
		}
		else
		{
			System.out.println("Invalid Otp...❌❌❌");
			System.out.println("please try again...");
		}
		
		
	}
	else
	{
		System.out.println("Invalid mobile number...❌❌");
		System.out.println("mobile number must have contains 10 digits");
	}
	return status;
	
	}
	public int generateOTP()
	{
		Random random=new Random();
		int otp=random.nextInt(1000,9999);
		return otp;
	}
	public int menu()
	{
		System.out.println("1.add a vehicle");
		System.out.println("2.remove an vehicle");
		System.out.println("3.update the vehicle data");
		System.out.println("4.display all vehicle details");
		System.out.println("5 search a vehicle");
		System.out.println("6.exit");
		int choice =sc.nextInt();
		return choice;
	}
	private String vehicleBrand;
	private String vehicleColor;
	private String vehicleCost;
	private String vehicleType;

	public void addVehicle()
	{
		System.out.println("Enter the Vehicle Type");
		String vehicleType = sc.next();
		System.out.println("Enter the Vehicle Brand");
		String vehicleBrand = sc.next();
		System.out.println("enter vehicle model");
		String vehicleModel=sc.next();
		System.out.println("Enter the Vehicle Color");
		String vehicleColor = sc.next();
		System.out.println("Enter the Vehicle Cost");
		double vehicleCost = sc.nextDouble();
		System.out.println("enter the engine type");
		String engineType=sc.next();
		list.add(new Vehicle(vehicleType,vehicleBrand, vehicleModel,vehicleColor, vehicleCost,engineType));
		System.out.println("vehicle add details successfully");
		
	}
	public void displayvehicles()
	{
		System.out.println("\u001B[1m"+"\u001B[34m");
		System.out.printf("%64s","| JSP   AUTOMOBILES  |" );
		System.out.println("\u001B[0m");
		System.out.println("\u001B[31m"+"------------------------------------------------------------------------------------------------------------------"+"\u001B[0m");
	System.out.printf("%-15s %-20s %-20s %-20s %-20s %-20s","vehicle Type","vehicle Brand","vehicle model","vehicle color","vehicle Cost","engine type");
	System.out.println();
	System.out.println("\u001B[31m"+"----------------------------------------------------------------------------------------------------------------------"+"\u001B[0m");
	for(Vehicle vehicle:list)
	{
		System.out.printf("%-18s %-18s  %-22s %-15s %-22f %-10s",vehicle.getVehicleType(),vehicle.getVehicleBrand(),vehicle.getVehicleModel(),vehicle.getVehiclecolor(),vehicle.getVehicleCost(),vehicle.getEngineType());
		System.out.println();
		System.out.println("\u001B[31m"+"----------------------------------------------------------------------------------------------------------------------"+"\u001B[0m");
		
	}
	}
	public void removeVehicles()
	{
		System.out.println("enter the vehicle type");
		String vehicleType=sc.next();
		System.out.println("enter the vehicle brand");
		String vehicleBrand=sc.next();
		System.out.println("enter the vehicle model");
		String vehicleModel=sc.next();
		Iterator<Vehicle> vehicleIterator=list.iterator();
		boolean status=false;
		while(vehicleIterator.hasNext())
		{
			
			Vehicle vehicle=vehicleIterator.next();
			if(vehicle.getVehicleType().equalsIgnoreCase(vehicleType)
				&&(vehicle.getVehicleBrand().equalsIgnoreCase(vehicleBrand))
				&&(vehicle.getVehicleModel().equalsIgnoreCase(vehicleModel)))
			{
				vehicleIterator.remove();
				status=true;
				break;
			}
				
		}
		
			if(status)
			{
			System.out.println("vehicle removed successfullry");
			}
		else
		{
			System.out.println("vehicle not found for the enterd list");
		}
	}
	
	public void updateVehicleList()
	{
		System.out.println("enter vehicle model");
		String vehicleModel=sc.next();
		boolean status=false;
		for(Vehicle vehicle:list)
		{
//			if(vehicle.getVehicleType().equalsIgnoreCase(vehicleType)
//					&&(vehicle.getVehicleBrand().equalsIgnoreCase(vehicleBrand))
//					&&(vehicle.getVehicleModel().equalsIgnoreCase(vehicleModel)))
			if(vehicle.getVehicleModel().equalsIgnoreCase(vehicleModel))
			{
			
				System.out.println("vehicle present");
				System.out.println("enter the new cost");
				double newCost=sc.nextDouble();
				vehicle.setVehicleCost(newCost);
				status=true;
				System.out.println("vehicle cost updated successfully");
				System.out.println(vehicle);
				break;
					}
		}
		if(!status)
		{
		   System.out.println("vehicle details not updated");	
		}
	}
	
	public void searchVehicle()
	{
		System.out.println("enter the vehicle brand");
		String vehicleBrand=sc.next();
		System.out.println("enter the vehicle model");
		String vehicleModel=sc.next();
		boolean status=false;
		for(Vehicle vehicle:list)
		{
			if(vehicle.getVehicleBrand().equalsIgnoreCase(vehicleBrand)
					&& vehicle.getVehicleModel().equalsIgnoreCase(vehicleModel))
					{
				System.out.println("vehicle present");
				status=true;
				System.out.println(vehicle);
				break;
					}
			
		}
		if(!status)
		{
			System.out.println("vehicle not found for entered the list...");
		}
		
	}
	
	public void animateString(String string) throws InterruptedException
	{
		for(int i=0;i<string.length();i++)
		{
			System.out.print(string.charAt(i));
			Thread.sleep(100);
		}
		System.out.println();
	}
}



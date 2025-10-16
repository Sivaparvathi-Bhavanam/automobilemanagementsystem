package com.AutoMobile_Management_System;
/*
 * \u001B[0m-->reset

 * \u001B[1m-->Bold
 *-------Text colors-------- 
 * \u001B[31m-->red
 * \u001B[32m-->green
 * \u001B[33m-->yellow
 *\u001B[34m-->blue
 *\u001B[35m-->purple
 * \u001B[36m--> cyan
 * \u001B[37m-->grey
 * ------------------text backgrund colors--------------
 * \u001B[41m-->red
 *\u001B[42m-->green
 * u001B[43m-->yellow
 * u001B[44m-->blue
 * u001B[45m-->purple
 * u001B[46m-->cyan
 * u001B[47m-->grey
 * */
 


/*
 * printing the output in table format
 * using %- using in printf method
 * here % means start the letters or spaces
 * - means move to the forward direction
 */



public class Demo
{
	private String vehicleType;
	private String vehicleBrand;
	private String vehicleModel;
	private String vehiclecolor;
	private double vehicleCost;
	private String engineType;
	
	public static void display()
	{
		System.out.println("\u001B[1m"+"\u001B[34m");
		System.out.printf("%64s","| JSP   AUTOMOBILES  |" );
		System.out.println("\u001B[0m");
		System.out.println("\u001B[31m"+"----------|----------|-----------|-----------|------------|-----------|---------------|----------------|------------------"+"\u001B[0m");
	System.out.printf("%-15s %-20s %-20s %-20s %-20s %-20s","vehicle Type","vehicle Brand","vehicle model","vehicle color","vehicle Cost","engine type");
	System.out.println();
	System.out.println("\u001B[31m"+"--------|-------------|----------|----------|--------------|-----------|---------------|------------------|-------------------"+"\u001B[0m");
	}
	public static void main(String[] args) {
//		System.out.println("Hello world.....");
//		
//		System.out.println("\u001B[1m"+"Hello world....."+"\u001B[0m");
//		System.out.println("\u001B[34m"+"\u001B[31m"+"Hello world....."+"\u001B[0m");
//		
//		System.out.println("\u001B[34m"+"\u001B[41m"+"Hello world....."+"\u001B[0m");
//		
//		
//		
//		System.out.printf("%-15s %-10s","name","age");
		display();
		
	}

}

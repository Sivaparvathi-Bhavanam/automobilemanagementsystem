package com.AutoMobile_Management_System;

public class Vehicle
{
	private String vehicleType;
	private String vehicleBrand;
	private String vehicleModel;
	private String vehiclecolor;
	private double vehicleCost;
	private String engineType;
	/**
	 * @param vehicleType
	 * @param vehicleBrand
	 * @param vehiclecolor
	 * @param vehicleCost
	 * @param engineType
	 */
	public Vehicle(String vehicleType, String vehicleBrand,String vehicleModel, String vehiclecolor, double vehicleCost,
			String engineType) {
		super();
		this.vehicleType = vehicleType;
		this.vehicleBrand = vehicleBrand;
		this.vehicleModel=vehicleModel;
		this.vehiclecolor = vehiclecolor;
		this.vehicleCost = vehicleCost;
		this.engineType = engineType;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	public String getVehicleBrand() {
		return vehicleBrand;
	}
	public void setVehicleBrand(String vehicleBrand) {
		this.vehicleBrand = vehicleBrand;
	}
	public String getVehicleModel() {
		return vehicleModel;
	}
	public void setVehicleModel(String vehicleModel) {
		this.vehicleModel = vehicleModel;
	}
	public String getVehiclecolor() {
		return vehiclecolor;
	}
	public void setVehiclecolor(String vehiclecolor) {
		this.vehiclecolor = vehiclecolor;
	}
	public double getVehicleCost() {
		return vehicleCost;
	}
	public void setVehicleCost(double vehicleCost) {
		this.vehicleCost = vehicleCost;
	}
	public String getEngineType() {
		return engineType;
	}
	public void setEngineType(String engineType) {
		this.engineType = engineType;
	}
	@Override
	public String toString() {
		return "Vehicle [vehicleType=" + vehicleType + ", vehicleBrand=" + vehicleBrand + ", vehicleModel="
				+ vehicleModel + ", vehiclecolor=" + vehiclecolor + ", vehicleCost=" + vehicleCost + ", engineType="
				+ engineType + "]";
	}
	
	
	
	
}
	
	
	
	
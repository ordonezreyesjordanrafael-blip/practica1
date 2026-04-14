/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresalogistica;

public class Route {
    public String date;
    public String deliveryArea;
    public double distanceTraveled;
    public int numPackTrans;
    public double estimatedTravelTime;  // CORREGIDO: eliminado duplicado 'estimTravelTime', renombrado a 'estimatedTravelTime'
    public Driver assingDriver;
    public Vehicle assingVehicle;

    public Route(String date, String deliveryArea, double distance, int packages, double time, Driver driver, Vehicle vehicle) {
        this.date = date;
        this.deliveryArea = deliveryArea;
        this.distanceTraveled = distance;
        this.numPackTrans = packages;
        this.estimatedTravelTime = time;  
        this.assingDriver = driver;
        this.assingVehicle = vehicle;
    }

    public int getPackTransported() { return numPackTrans; }
    public double getDistanceTraveled() { return distanceTraveled; }
    public Vehicle getAssingVehicle() { return assingVehicle; }
    public double getEstimatedTravelTime() { return estimatedTravelTime; } 


}


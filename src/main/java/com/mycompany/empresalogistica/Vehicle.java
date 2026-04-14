/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresalogistica;

public class Vehicle {
    public String interCode;
    public String plateNumber;
    public String brand;
    public double maxCapacity;
    public int battery;
    public String status;

    public Vehicle(String interCode, String plateNumber, String brand, double maxCapacity) {
        this.interCode = interCode;
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.maxCapacity = maxCapacity;
        this.battery = 100;
        this.status = "OFF";
    }

    public void updateBattery(int consumption) {
        this.battery -= consumption;
        if (this.battery < 0) this.battery = 0;
    }

    public boolean isAvailable() {
        return this.status.equals("OFF") && this.battery > 15;
    }

    public String getCode() { return interCode; }
    public int getBattery() { return battery; }
    public void setStatus(String status) { this.status = status; }

}


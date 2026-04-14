/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresalogistica;

public class Driver {
    public String name;           
    public String lastName;
    public String idNumber;
    public String licenseNumber;
    public int yearsExperience;

    public Driver(String name, String lastName, String idNumber, String licenseNumber, int yearsExperience) {
        this.name = name;
        this.lastName = lastName;
        this.idNumber = idNumber;
        this.licenseNumber = licenseNumber;
        this.yearsExperience = yearsExperience;
    }

    public int getYearsExperience() { return yearsExperience; }
    public String getName() { return name + " " + lastName; }


}


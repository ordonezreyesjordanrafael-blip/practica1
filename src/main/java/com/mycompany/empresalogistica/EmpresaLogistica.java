package com.mycompany.empresalogistica;

import java.util.Scanner;

public class EmpresaLogistica {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("=REGISTRAR CONDUCTOR =");
            System.out.print("Nombre: ");
            String name = sc.nextLine();
            
            System.out.print("Apellido: ");
            String lastName = sc.nextLine();
            
            System.out.print("Número de cédula: ");
            String idNumber = sc.nextLine();
            
            System.out.print("Número de licencia: ");
            String licenseNumber = sc.nextLine();
            
            System.out.print("Años de experiencia: ");
            int yearsExperience = Integer.parseInt(sc.nextLine());
            
            Driver driver = new Driver(name, lastName, idNumber, licenseNumber, yearsExperience);
            
            System.out.println("\n= REGISTRAR VEHÍCULO =");
            System.out.print("Código interno: ");
            String interCode = sc.nextLine();
            
            System.out.print("Placa: ");
            String plateNumber = sc.nextLine();
            
            System.out.print("Marca: ");
            String brand = sc.nextLine();
            
            System.out.print("Capacidad máxima (kg): ");
            double maxCapacity = Double.parseDouble(sc.nextLine());
            
            Vehicle vehicle = new Vehicle(interCode, plateNumber, brand, maxCapacity);
            
            
            System.out.println("\n= REGISTRAR RUTA =");
            System.out.print("Fecha (YYYY-MM-DD): ");
            String date = sc.nextLine();
            
            System.out.print("Área de entrega: ");
            String deliveryArea = sc.nextLine();
            
            System.out.print("Distancia recorrida (km): ");
            double distance = Double.parseDouble(sc.nextLine());
            
            System.out.print("Número de paquetes: ");
            int packages = Integer.parseInt(sc.nextLine());
            
            System.out.print("Tiempo estimado de viaje (horas): ");
            double time = Double.parseDouble(sc.nextLine());
            
            vehicle.setStatus("ON");
            Route route = new Route(date, deliveryArea, distance, packages, time, driver, vehicle);
System.out.println("\n= RESUMEN =");

System.out.println("\n--- CONDUCTOR ---");
System.out.println("Nombre: " + driver.getName());
System.out.println("Cédula: " + driver.idNumber);
System.out.println("Licencia: " + driver.licenseNumber);
System.out.println("Experiencia: " + driver.yearsExperience + " años");

System.out.println("\n--- VEHÍCULO ---");
System.out.println("Código: " + vehicle.interCode);
System.out.println("Placa: " + vehicle.plateNumber);
System.out.println("Marca: " + vehicle.brand);
System.out.println("Capacidad: " + vehicle.maxCapacity + " kg");
System.out.println("Batería: " + vehicle.battery + "%");

System.out.println("\n--- RUTA ---");
System.out.println("Fecha: " + route.date);
System.out.println("Área: " + route.deliveryArea);
System.out.println("Distancia: " + route.distanceTraveled + " km");
System.out.println("Paquetes: " + route.numPackTrans);
System.out.println("Tiempo estimado: " + route.estimatedTravelTime + " h");
        }
    }
}

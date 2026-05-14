package com.MultithreadingProject;

class CarDashboard {
    public static void main(String[] args) {
        // Create the two threads
        Speedometer speedThread = new Speedometer();
        FuelGauge fuelThread = new FuelGauge();

        System.out.println("--- CAR STARTED ---");

        speedThread.start();
        fuelThread.start();
    }
}

// Thread 1: Speed 
class Speedometer extends Thread {
    public void run() {
        try {
            for (int speed = 0; speed <= 100; speed += 10) {
                System.out.println("Checking Speed...  " + speed + " km/h");
                Thread.sleep(1000); // Wait 1 second
            }
            System.out.println("\n---️ MAX SPEED REACHED! ---");
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

// Thread 2: Fuel 
class FuelGauge extends Thread {
    public void run() {
        try {
            for (int fuel = 100; fuel >= 0; fuel -= 20) {
                System.out.println("\t\t\t\t Fuel Level: " + fuel + "%");
                Thread.sleep(1500); 
            }
            System.out.println("\n\t\t\t\t --- LOW FUEL! ---");
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

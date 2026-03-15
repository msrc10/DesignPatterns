package Creational.Factory;

public class main {
    public static void main(String[] args) {

        vehicle v1 = vehicleFactory.getVehicle("Car");
        v1.start();
        v1.stop();

        vehicle v2 = vehicleFactory.getVehicle("Bike");
        v2.start();
        v2.stop();

        vehicle v3 = vehicleFactory.getVehicle("Truck");
        v3.start();
        v3.stop();
        
    }
}

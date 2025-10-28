public class Main {
    public static void main(String[] args) {
        Moped slowRide = new Moped();
        slowRide.setNumberOfPassengers(1);
        slowRide.setColor("Red");
        slowRide.setFuelCapacity(5);

        Car daily = new Car();
        daily.setColor("Blue");
        daily.setNumberOfPassengers(5);
        daily.setFuelCapacity(15);

        SemiTruck hauler = new SemiTruck();
        hauler.setNumberOfPassengers(3);
        hauler.setColor("Yellow");
        hauler.setCargoCapacity(20000);
        hauler.setFuelCapacity(50);

        Hovercraft floater = new Hovercraft();
        floater.setColor("Purple");
        floater.setNumberOfPassengers(2);
        floater.setFuelCapacity (0);

        // quick checks
        System.out.println("slow Moped Passengers: " + slowRide.getNumberOfPassengers());
        System.out.println("Daily Car Passengers: " + daily.getNumberOfPassengers());
        System.out.println("Hauler Truck Passengers: " + hauler.getNumberOfPassengers());
        System.out.println("Water Hovercraft Passengers: " + floater.getNumberOfPassengers());
        System.out.println("slow Moped Fuel Gallons " + slowRide.getFuelCapacity());
        System.out.println("Daily Car Fuel Gallons " + daily.getFuelCapacity());
        System.out.println("Hauler Truck Fuel Gallons " + hauler.getFuelCapacity());
        System.out.println("Water Hovercraft Fuel Electric " + floater.getFuelCapacity());

    }
}

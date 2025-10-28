public class Vehicle {
    private String color;
    private int numberOfPassengers;
    private int cargoCapacity;
    private int fuelCapacity;

    // setters
    public void setColor(String color) { this.color = color; }
    public void setNumberOfPassengers(int n) { this.numberOfPassengers = n; }
    public void setCargoCapacity(int c) { this.cargoCapacity = c; }
    public void setFuelCapacity(int f) { this.fuelCapacity = f; }

    // getters
    public String getColor() { return color; }
    public int getNumberOfPassengers() { return numberOfPassengers; }
    public int getCargoCapacity() { return cargoCapacity; }
    public int getFuelCapacity() { return fuelCapacity; }
}
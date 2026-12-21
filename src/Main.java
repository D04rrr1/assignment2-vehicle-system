public class Main {
    public static void main(String[] args) {
        // Create drivers.
        Driver driver1 = new Driver("Alex", "DL001");
        Driver driver2 = new Driver("Sam", "DL002");

        // Create different types of vehicles.
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2023, false);
        Truck truck = new Truck("Volvo", 2021, 15.5, 3);

        // One driver can be assigned to multiple vehicles.
        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        // Store different subclasses in one Vehicle array.
        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.displayDriverInfo();

            System.out.println("--------------------");
        }
    }
}
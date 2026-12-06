
public class Vehicle {

    public static String MAKE = "Augur";
    public static int numVehicles = 0;

    private String chassisNo;
    private String model;

    // Constructor
    public Vehicle(String model) {
        numVehicles++;
        this.chassisNo = "ch" + numVehicles;
        this.model = model;

        System.out.println("Vehicle manufactured");
    }

    // Getter chassis number
    public String getChassisNo() {
        return chassisNo;
    }

    // Setter chassis number
    public void setChassisNo(String chassisNo) {
        this.chassisNo = chassisNo;
    }

    // Getter model
    public String getModel() {
        return model;
    }

    // Setter model
    public void setModel(String model) {
        this.model = model;
    }

    // Mengubah static variable MAKE
    public static void setMake(String make) {
        MAKE = make;
    }

    // Method toString
    @Override
    public String toString() {
        return "The vehicle is manufactured by: " + MAKE
                + "\nThe model type is " + model
                + "\nThe chassis number is " + chassisNo
                + "\nThe engine make is " + Engine.getMAKE()
                + "\nThe engine capacity is "
                + Engine.getCAPACITY() + "cc";
    }

    // Nested Static Class
    public static class Engine extends Vehicle {

        private static final String MAKE = "Predicter";
        private static final int CAPACITY = 1600;

        public Engine(String model) {
            super(model);
        }

        public static String getMAKE() {
            return MAKE;
        }

        public static int getCAPACITY() {
            return CAPACITY;
        }
    }
}
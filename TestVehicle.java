public class TestVehicle {
    public static void main(String[] args) {

        // Nomor 1
        System.out.println("Manufacturer: " + Vehicle.MAKE);

        System.out.println("Number of vehicles manufactured: "
                + Vehicle.numVehicles);

        // Membuat vehicle pertama
        Vehicle vehicle1 = new Vehicle("Vision");

        System.out.println(vehicle1.toString());

        // Membuat vehicle kedua
        Vehicle vehicle2 = new Vehicle("Edict");

        System.out.println(vehicle2.toString());

        // Nomor 2
        vehicle2.setMake("Seer");

        System.out.println("\n=== NOMOR 2 ===");

        System.out.println(vehicle1.toString());
        System.out.println(vehicle2.toString());

        // Nomor 4
        Vehicle.Engine vehicle3 =
                new Vehicle.Engine("Fortune");

        System.out.println("\n=== NOMOR 4 ===");

        System.out.println(
                "Vehicle number " + vehicle3.getChassisNo()
                + " is a " + vehicle3.getModel()
                + " model and has an engine capacity of "
                + Vehicle.Engine.getCAPACITY() + "cc"
        );

        // Total kendaraan
        System.out.println("\nNumber of vehicles manufactured: "
                + Vehicle.numVehicles);
    }
}

// Interface definition
interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

// Base class
class VehicleParking {
    protected String vehicleNumber;
    protected String vehicleType;
    protected int parkingHours;

    public VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

// Derived class for Two-Wheelers
class TwoWheeler extends VehicleParking implements ParkingCharge {

    public TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two-Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 0) {
            return 0;
        } else if (parkingHours <= 2) {
            return parkingHours * 20.0;
        } else {
            return (2 * 20.0) + ((parkingHours - 2) * 10.0);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("--- Parking Receipt ---");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.println("Total Charge   : Rs. " + calculateCharge());
        System.out.println("-----------------------\n");
    }
}

// Derived class for Four-Wheelers
class FourWheeler extends VehicleParking implements ParkingCharge {

    public FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four-Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 0) {
            return 0;
        } else if (parkingHours <= 2) {
            return parkingHours * 50.0;
        } else {
            return (2 * 50.0) + ((parkingHours - 2) * 30.0);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("--- Parking Receipt ---");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.println("Total Charge   : Rs. " + calculateCharge());
        System.out.println("-----------------------\n");
    }
}

// Main class to demonstrate runtime polymorphism
public class ParkingSystemDemo {
    public static void main(String[] args) {
        // Declaring an interface reference
        ParkingCharge vehicleRef;

        // Pointing interface reference to a TwoWheeler object (4 hours -> 2*20 + 2*10 = 60)
        vehicleRef = new TwoWheeler("KA-01-AB-1234", 4);
        vehicleRef.displayParkingDetails();

        // Pointing interface reference to a FourWheeler object (5 hours -> 2*50 + 3*30 = 190)
        vehicleRef = new FourWheeler("KA-05-XY-9876", 5);
        vehicleRef.displayParkingDetails();
    }
}

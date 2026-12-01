
interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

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


class TwoWheeler extends VehicleParking implements ParkingCharge {
    
    public TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        } else {
            return (2 * 20) + ((parkingHours - 2) * 10);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number  : " + vehicleNumber);
        System.out.println("Vehicle Type    : " + vehicleType);
        System.out.println("Parking Duration: " + parkingHours + " hours");
        System.out.println("Total Charge    : Rs. " + calculateCharge());
        System.out.println("------------------------------------");
    }
}


class FourWheeler extends VehicleParking implements ParkingCharge {
    
    public FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        } else {
            return (2 * 50) + ((parkingHours - 2) * 30);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number  : " + vehicleNumber);
        System.out.println("Vehicle Type    : " + vehicleType);
        System.out.println("Parking Duration: " + parkingHours + " hours");
        System.out.println("Total Charge    : Rs. " + calculateCharge());
        System.out.println("------------------------------------");
    }
}


public class ParkingSystem {
    public static void main(String[] args) {
        System.out.println("--- Parking System Receipts ---\n");


        ParkingCharge chargeRef;


        chargeRef = new TwoWheeler("KA-01-HE-1234", 5); 
        System.out.println("Processing Two Wheeler System Check:");
        chargeRef.displayParkingDetails();


        chargeRef = new FourWheeler("DL-03-CC-5678", 4); 
        System.out.println("Processing Four Wheeler System Check:");
        chargeRef.displayParkingDetails();
    }
}

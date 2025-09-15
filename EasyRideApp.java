import java.util.Scanner;

abstract class Ride {
    private String driver;
    private String vehicleNo;
    private double distanceInKm;

    public Ride(String driver, String vehicleNo, double distanceInKm) {
        this.driver = driver;
        this.vehicleNo = vehicleNo;
        this.distanceInKm = distanceInKm;
    }

    public String getDriver() {
        return driver;
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public double getDistanceInKm() {
        return distanceInKm;
    }

    public abstract double calculateFare();
}

class BikeRide extends Ride {
    public BikeRide(String driver, String vehicleNo, double distanceInKm) {
        super(driver, vehicleNo, distanceInKm);
    }

    @Override
    public double calculateFare() {
        return getDistanceInKm() * 10;
    }
}

class CarRide extends Ride {
    public CarRide(String driver, String vehicleNo, double distanceInKm) {
        super(driver, vehicleNo, distanceInKm);
    }

    @Override
    public double calculateFare() {
        return getDistanceInKm() * 20;
    }
}

class InvalidRideTypeException extends Exception {
    public InvalidRideTypeException(String message) {
        super(message);
    }
}

public class EasyRideApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter ride type (bike or car): ");
            String rideType = sc.nextLine().trim().toLowerCase();

            System.out.print("Enter distance in km: ");
            double distance = sc.nextDouble();

            if (distance <= 0) {
                System.out.println("Distance must be greater than 0.");
                return;
            }

            Ride ride;

            if (rideType.equals("bike")) {
                ride = new BikeRide("Ravi Kumar", "BIK1234", distance);
            } else if (rideType.equals("car")) {
                ride = new CarRide("Anita Sharma", "CAR5678", distance);
            } else {
                throw new InvalidRideTypeException("Invalid ride type entered.");
            }

            System.out.println("Driver: " + ride.getDriver());
            System.out.println("Vehicle No: " + ride.getVehicleNo());
            System.out.println("Distance: " + ride.getDistanceInKm() + " km");
            System.out.println("Fare: ₹" + ride.calculateFare());

        } catch (InvalidRideTypeException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input. Please try again.");
        } finally {
            sc.close();
        }
    }
}

public class ParkingSession {
    private final int sessionId;
    private String vehicleCategory;
    private int durationHours;
    private double hourlyRate;
    private boolean isPaid;


    public ParkingSession(int sessionId, String vehicleCategory) {
        double rate = determineHourlyRate(vehicleCategory);
        if (rate < 0) {
            throw new IllegalArgumentException("Invalid vehicle category: " + vehicleCategory);
        }
        this.sessionId = sessionId;
        this.vehicleCategory = vehicleCategory;
        this.hourlyRate = rate;
        this.durationHours = 0;
        this.isPaid = false;
    }


    private double determineHourlyRate(String category) {
        if (category == null) return -1;
        switch (category.trim().toLowerCase()) {
            case "motorcycle":
                return 30.0;
            case "car":
                return 60.0;
            case "suv":
                return 100.0;
            default:
                return -1;
        }
    }

    // Getters
    public int getSessionId() {
        return sessionId;
    }

    public String getVehicleCategory() {
        return vehicleCategory;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public boolean isPaid() {
        return isPaid;
    }


    public void setVehicleCategory(String vehicleCategory) {
        if (isPaid) {
            System.out.println("Cannot update vehicle category: parking session is already Paid.");
            return;
        }
        double rate = determineHourlyRate(vehicleCategory);
        if (rate < 0) {
            System.out.println("Update rejected: Invalid vehicle category '" + vehicleCategory + "'.");
            return;
        }
        this.vehicleCategory = vehicleCategory;
        this.hourlyRate = rate;
    }

    public void setDurationHours(int durationHours) {
        if (isPaid) {
            System.out.println("Cannot update duration: parking session is already Paid.");
            return;
        }
        if (durationHours < 0) {
            System.out.println("Update rejected: Duration cannot be negative.");
            return;
        }
        this.durationHours = durationHours;
        System.out.println("Parking duration updated to " + durationHours + " hours.");
    }


    public double calculateTotalFee() {
        double baseFee = durationHours * hourlyRate;
        double surcharge = (durationHours > 5) ? 200.0 : 0.0;
        return baseFee + surcharge;
    }


    public void processPayment() {
        if (isPaid) {
            System.out.println("Session is already paid.");
            return;
        }
        this.isPaid = true;
        System.out.println("Payment recorded successfully. Status: Paid");
    }
    public void displayDetails() {
        System.out.println("Session ID: " + sessionId +
                " | Vehicle: " + vehicleCategory +
                " | Hours: " + durationHours +
                " | Status: " + (isPaid ? "Paid" : "Unpaid"));
    }


    public void displayFinalDetails() {
        System.out.println("Final: Session " + sessionId +
                " | " + vehicleCategory +
                " | " + durationHours + " hours" +
                " | PKR " + (int) calculateTotalFee() +
                " | " + (isPaid ? "Paid" : "Unpaid"));
    }


    public static void main(String[] args) {

        ParkingSession session = new ParkingSession(301, "Car");


        session.displayDetails();


        session.setDurationHours(6);


        int hours = session.getDurationHours();
        int rate = (int) session.getHourlyRate();
        int totalFee = (int) session.calculateTotalFee();
        System.out.println("Parking charge: (" + hours + " x " + rate + ") + 200 = PKR " + totalFee);


        session.processPayment();

        session.setDurationHours(8);

        session.displayFinalDetails();
    }
}

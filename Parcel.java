// implementing interfaces for tracking and billing
interface Trackable {
    String getTrackingStatus();
}
interface Billable {
    double calculateShippingCost();
}

public class Parcel implements Trackable, Billable {
    private String trackingId;
    protected double weightKg;
    protected String status;
    public String destination;

    public Parcel(String trackingId, double weightKg, String destination) {
        this.trackingId = trackingId;
        this.weightKg = weightKg;
        this.destination = destination;
        this.status = "Order Created";
    }

    @Override
    public String getTrackingStatus() {
        return "[" + trackingId + "] Status: " + status + " (Destination: " + destination + ")";
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public double calculateShippingCost() {
        return weightKg * 5.0;
    }
}
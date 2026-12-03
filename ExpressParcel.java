public final class ExpressParcel extends Parcel {
    private double priorityFee;
    protected String courierName;

    public ExpressParcel(String trackingId, double weightKg, String destination,
                         double priorityFee, String courierName) {
        super(trackingId, weightKg, destination);
        this.priorityFee = priorityFee;
        this.courierName = courierName;
    }

    public double getPriorityFee() {
        return priorityFee;
    }

    protected void setPriorityFee(double priorityFee) {
        this.priorityFee = priorityFee;
    }

    @Override
    public double calculateShippingCost() {
        return super.calculateShippingCost() + priorityFee;
    }
}
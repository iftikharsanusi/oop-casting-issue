public class StandardParcel extends Parcel {
    private int estimatedDays;
    protected boolean signatureRequired;

    public StandardParcel(String trackingId, double weightKg, String destination,
                          int estimatedDays, boolean signatureRequired) {
        super(trackingId, weightKg, destination);
        this.estimatedDays = estimatedDays;
        this.signatureRequired = signatureRequired;
    }

    public int getEstimatedDays() {
        return estimatedDays;
    }

    public void setEstimatedDays(int estimatedDays) {
        this.estimatedDays = estimatedDays;
    }

    @Override
    public double calculateShippingCost() {
        double signatureFee = signatureRequired ? 3.00 : 0.00;
        return super.calculateShippingCost() + signatureFee;
    }
}
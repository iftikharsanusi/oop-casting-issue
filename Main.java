public class Main {
    // Method to print the summary of a parcel
    private static void printSummary(Parcel parcel) {
        System.out.println("Tracking   : " + parcel.getTrackingStatus());
        System.out.println("Total Cost : RM" + parcel.calculateShippingCost());
        System.out.println("-------------------------------");
    }

    // Main method to demonstrate the functionality of StandardParcel and ExpressParcel
    public static void main(String[] args) {
        System.out.println("Online Parcel Delivery System");

        // object creation and method calls for StandardParcel
        Parcel standard = new StandardParcel("STD-101", 2.5, "Kuala Lumpur", 4, true);
        standard.setStatus("In Transit");
        ((StandardParcel) standard).setEstimatedDays(3);
        ((StandardParcel) standard).getEstimatedDays();
        System.out.println("Standard Parcel ETA: " + ((StandardParcel)standard).getEstimatedDays() + " days");
        printSummary(standard);

        // object creation and method calls for ExpressParcel
        Parcel express = new ExpressParcel("EXP-202", 1.8, "Penang", 12.00, "FlashAir");
        express.setStatus("Out for Delivery");
        //express.setPriorityFee(15.00);
        //System.out.println("Express Priority Fee: $" + express.getPriorityFee());
        printSummary(express);

        Parcel parcel1 = new StandardParcel("P001", 2.5, "Malaysia", 3, true);
        printSummary(parcel1);

        //Parcel parcel2 = new ExpressParcel("P002", 5.0, "Singapore", 1);

System.out.println(standard.getClass().getSimpleName());
//System.out.println(parcel2.getClass().getSimpleName());




    }



}
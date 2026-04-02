public class Parcel {

    String destination;
    double weight;
    boolean fragile;

    void showInfo() {
        System.out.println("Destination: " + destination);
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Fragile: " + fragile);
    }

    boolean isHeavy() {
        return weight > 5.0;
    }
}
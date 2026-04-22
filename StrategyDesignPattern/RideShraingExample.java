// Strategy Pattern Example: Ride Sharing App

// --- Pricing Strategy Interface ---
interface PricingStrategy {
    double calculateFare(double distance);
}

// --- Pricing Implementations ---
class NormalPricing implements PricingStrategy {
    public double calculateFare(double distance) {
        return distance * 10;
    }
}

class SurgePricing implements PricingStrategy {
    public double calculateFare(double distance) {
        return distance * 20;
    }
}

class DiscountPricing implements PricingStrategy {
    public double calculateFare(double distance) {
        return distance * 8;
    }
}

// --- Payment Strategy Interface ---
interface PaymentStrategy {
    void pay(double amount);
}

// --- Payment Implementations ---
class CardPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Card");
    }
}

class UPIPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}

class CashPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Cash");
    }
}

// --- Context Class ---
class Ride {
    private PricingStrategy pricingStrategy;
    private PaymentStrategy paymentStrategy;

    public Ride(PricingStrategy pricingStrategy, PaymentStrategy paymentStrategy) {
        this.pricingStrategy = pricingStrategy;
        this.paymentStrategy = paymentStrategy;
    }

    public void startRide(double distance) {
        double fare = pricingStrategy.calculateFare(distance);
        System.out.println("Fare calculated: " + fare);

        paymentStrategy.pay(fare);
    }
}

// --- Main Class ---
public class RideShraingExample {
    public static void main(String[] args) {

        Ride ride1 = new Ride(new NormalPricing(), new CardPayment());
        ride1.startRide(10);

        System.out.println("----------------");

        Ride ride2 = new Ride(new SurgePricing(), new UPIPayment());
        ride2.startRide(10);

        System.out.println("----------------");

        Ride ride3 = new Ride(new DiscountPricing(), new CashPayment());
        ride3.startRide(10);
    }
}
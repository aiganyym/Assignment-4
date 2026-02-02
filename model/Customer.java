package model;

public class Customer extends User implements LoyaltyMember {
    private int loyaltyPoints;

    public Customer(String name, String phone, int points) {
        super(name, phone);
        setLoyaltyPoints(points);
    }

    public void setLoyaltyPoints(int points) {
        if (points < 0) {
            throw new IllegalArgumentException("Loyalty points cannot be negative");
        }
        this.loyaltyPoints = points;
    }

    @Override
    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    @Override
    public void addPoints(int points) {
        if (points <= 0) {
            throw new IllegalArgumentException("Points to add must be > 0");
        }
        this.loyaltyPoints += points;
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    @Override
    public void displayInfo() {
        System.out.print("[Customer] ");
        displayBasic();
        System.out.println(" | Points: " + loyaltyPoints);
    }
}

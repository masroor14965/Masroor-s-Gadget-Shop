public class Gadget {
    private String brand;
    private double price;
    private double weight;
    private int batteryLife;
    private boolean available;

    public Gadget(String brand, double price, double weight, int batteryLife, boolean available) {
        this.brand = brand;
        this.price = price;
        this.weight = weight;
        this.batteryLife = batteryLife;
        this.available = available;
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Price: $" + price);
        System.out.println("Weight: " + weight + "g");
        System.out.println("Battery Life: " + batteryLife + " hours");
        System.out.println("Available: " + (available ? "Yes" : "No"));
    }

    public void toggleAvailability() {
        available = !available;
    }

    // Getters and setters omitted for brevity
}

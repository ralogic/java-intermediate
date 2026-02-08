package in.toolforfree;

public class Car {
    public String color;
    public String model;
    private double fuel;
    private long CostOfPurchase;

     Car(String color, String model, double fuel, long CostOfPurchase) {
        this.color = color;
        this.model = model;
        this.fuel = fuel;
        this.CostOfPurchase = CostOfPurchase;
    }


    @Override
    public String toString() {
        return "car{" +
                "color='" + color + '\'' +
                ", model='" + model + '\'' +
                ", fuel=" + fuel +
                ", CostOfPurchase=" + CostOfPurchase +
                '}';
    }
}

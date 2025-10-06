package ua.ucu.apps;

public class Flower {
    private double sepalLength;
    private FlowerColor color;
    private double price;

    public double getSepalLength() {
        return sepalLength;
    }
    public FlowerColor getColor() {
        return color;
    }
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setColor(FlowerColor color) {
        this.color = color;
    }
    
}

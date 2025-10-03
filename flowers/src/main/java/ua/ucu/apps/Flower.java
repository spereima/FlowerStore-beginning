package ua.ucu.apps;

public abstract class Flower {
    int sepalLength;
    String color;
    int price;

    public Flower(int sepalLength, String color, int price) {
        this.sepalLength = sepalLength;
        this.color = color;
        this.price = price;
    }
    
    public int getSepalLength() {
        return sepalLength;
    }
    public void setSepalLength(int sepalLength) {
        this.sepalLength = sepalLength;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }

    
}

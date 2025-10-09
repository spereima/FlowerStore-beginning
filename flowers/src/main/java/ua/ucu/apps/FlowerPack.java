package ua.ucu.apps;

public class FlowerPack {
    Flower flower;
    int amount;

    public FlowerPack(Flower flower, int amount) {
    }

    public double getPrice(){
        return flower.getPrice() * amount;
    }
}

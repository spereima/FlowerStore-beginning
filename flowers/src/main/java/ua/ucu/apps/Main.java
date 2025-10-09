package ua.ucu.apps;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Store store = new Store();

        Flower rose = new Flower(FlowerType.ROSE, 5, FlowerColor.RED);
        Flower chamomile = new Flower(FlowerType.CHAMOMILE, 3, FlowerColor.WHITE);
        Flower tulip = new Flower(FlowerType.TULIP, 8, FlowerColor.PINK);

        Flower searchFlower = new Flower(FlowerType.ROSE, 0, FlowerColor.RED);

        List<Flower> result = store.search(searchFlower);

        System.out.println("Знайдені квіти:");
        for (Flower f : result) {
            System.out.println("Колір: " + f.getColor() + ", Ціна: " + f.getPrice());
        }
    }
}
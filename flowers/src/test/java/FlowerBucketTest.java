import java.util.Random;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ua.ucu.apps.Flower;
import ua.ucu.apps.FlowerBucket;
import ua.ucu.apps.FlowerPack;
import ua.ucu.apps.Rose;

public class FlowerBucketTest {
    private static final Random RANDOM_GENERATOR = new Random();
    private static final int MAX_QUANTITY = 1000;
    private static final int MAX_PRICE = 100;

    private FlowerBucket flowerBucket;

    @BeforeEach
    public void init() {
        flowerBucket = new FlowerBucket();
    }

    @Test
    public void testPrice() {
        int price = RANDOM_GENERATOR.nextInt(MAX_PRICE);
        // System.out.println("price = " + price);
        int quantity = RANDOM_GENERATOR.nextInt(MAX_QUANTITY);
        // System.out.println("quantity = " + quantity);
        Flower flower = new Rose();
        flower.setPrice(price);
        FlowerPack flowerPack = new FlowerPack(flower, quantity);
        flowerBucket.add(flowerPack);
        Assertions.assertEquals(price * quantity, flowerBucket.getPrice());
    }

    @Test
    public void testMultiplePacksPrice() {
        int price1 = RANDOM_GENERATOR.nextInt(MAX_PRICE);
        int quantity1 = RANDOM_GENERATOR.nextInt(MAX_QUANTITY);
        Flower flower1 = new Rose();
        flower1.setPrice(price1);
        FlowerPack pack1 = new FlowerPack(flower1, quantity1);

        int price2 = RANDOM_GENERATOR.nextInt(MAX_PRICE);
        int quantity2 = RANDOM_GENERATOR.nextInt(MAX_QUANTITY);
        Flower flower2 = new Rose();
        flower2.setPrice(price2);
        FlowerPack pack2 = new FlowerPack(flower2, quantity2);

        flowerBucket.add(pack1);
        flowerBucket.add(pack2);

        double expectedTotal = (price1 * quantity1) + (price2 * quantity2);
        Assertions.assertEquals(expectedTotal, flowerBucket.getPrice());
    }

    @Test
    public void TestEmptyBucket(){
        FlowerBucket b = new FlowerBucket();
        Assertions.assertEquals(0, b.getPrice());
    }

}

package org.example;

import java.util.Random;

public class Caretaker implements Runnable{
    @Override
    public void run() {
        while (true) {
            try {
                Random random = new Random();
                Thread.sleep(2000);
                int a = random.nextInt(10);
                ZooApp.foodStore.addFood(a, "Baxici");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}

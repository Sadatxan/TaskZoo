package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ZooApp {
    public static FoodStore foodStore = new FoodStore();
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(4);

        Lion lion = new Lion("Lion", foodStore);
        Rabbit rabbit = new Rabbit("Rabbit",foodStore);
        Monkey monkey = new Monkey("Monkey",foodStore);

        Caretaker caretaker = new Caretaker();


            executorService.submit(caretaker);
            executorService.submit(lion);
            executorService.submit(rabbit);
            executorService.submit(monkey);

    }
}

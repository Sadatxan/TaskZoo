package org.example;

public class Rabbit extends Animal implements Runnable {
    public Rabbit(String name,FoodStore f){
        this.name=name;
        this.store=f;
    }
    @Override
    void eat() {
        try {
            store.eatFood(name);
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void run() {
        while (true) {
            eat();
        }
    }
}

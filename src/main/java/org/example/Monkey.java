package org.example;

public class Monkey extends Animal implements Runnable {
    public Monkey(String name,FoodStore f){
        this.name=name;
        this.store=f;
    }
    @Override
    void eat() {
        try {
            store.eatFood(name);
            Thread.sleep(3000);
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

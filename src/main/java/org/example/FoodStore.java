package org.example;

public class FoodStore {
    private static volatile int foodCount = 50;

    synchronized void eatFood(String animal) {
        try {
            if (this.foodCount <= 0) {
                throw new MyException("Yem yoxdur a bala");
            }
            if (animal.equalsIgnoreCase("Lion")) {
                this.foodCount = this.foodCount - 3;
                System.out.println("Lion yemek 3 dene yedi qalib  " + this.getFoodCount());
            } else if (animal.equalsIgnoreCase("rabbit")) {
                this.foodCount = this.foodCount - 1;
                System.out.println("Rabbit yemek 1 dene yedi qalib  " + this.getFoodCount());
            } else if (animal.equalsIgnoreCase("monkey")) {
                this.foodCount = this.foodCount - 2;
                System.out.println("Monkey yemek 2 dene yedi qalib  " + this.getFoodCount());
            }

        } catch (MyException e) {
            System.err.println(e.getMessage());
        }

    }


    synchronized void addFood(int amount, String caretaker) {
        this.foodCount += amount;
        System.out.println(caretaker+" yemi elave etdi  "+amount+" dene");
    }


    int getFoodCount() {
        return this.foodCount;
    }

}

package org.example;

public class VipFeedingRoom {
    	static synchronized void feedVip(String animal){
            ZooApp.foodStore.eatFood(animal);
        }
}

package com.enset.tp;

public class MobileApp implements ObserverInterface {
    @Override
    public void update(float price) {
        System.out.println("Mobile App notification: Price updated to " + price);
    }
}

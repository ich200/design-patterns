package com.enset.tp;

public class WallDisplay implements ObserverInterface{
    @Override
    public void update(float price) {
        System.out.println("Wall Board: Price is now " + price);
    }
}
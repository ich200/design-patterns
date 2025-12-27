package com.enset.tp;

public class Logger implements ObserverInterface{
    @Override
    public void update(float price) {
        System.out.println("Log: Price changed to " + price);
    }
}
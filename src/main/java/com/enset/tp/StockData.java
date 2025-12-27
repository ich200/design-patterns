package com.enset.tp;

import java.util.ArrayList;
import java.util.List;

public class StockData implements SubjectInterface {
    private List<ObserverInterface> observers;
    private float price;

    public StockData () {
        this.price = 0;
        observers = new ArrayList<>();
    }
    @Override
    public void registerObserver(ObserverInterface obs) {
        observers.add(obs);
    }

    @Override
    public void removeObserver(ObserverInterface obs) {
        observers.remove(obs);
    }

    public void setPrice(int newPrice) {
        this.price = newPrice;
        notifyObservers(this.price);
    }

    @Override
    public void notifyObservers(float price) {
        for(ObserverInterface obs : observers) {
            obs.update(price);
        }
    }
}
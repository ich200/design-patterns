package com.enset.tp;

public interface SubjectInterface {
    void registerObserver(ObserverInterface obs);
    void removeObserver(ObserverInterface obs);
    void notifyObservers(float price);
}
package com.enset.tp;

public class Main {
    public static void main(String[] args) {
        StockData stockData = new StockData();
        MobileApp mobileApp = new MobileApp();
        stockData.registerObserver(mobileApp);
        stockData.registerObserver(new WallDisplay());
        stockData.notifyObservers(5);
        stockData.registerObserver(new Logger());
        stockData.notifyObservers(10);
        stockData.removeObserver(mobileApp);
        stockData.notifyObservers(555);
    }
}
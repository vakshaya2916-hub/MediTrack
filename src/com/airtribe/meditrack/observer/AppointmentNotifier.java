package com.airtribe.meditrack.observer;

import java.util.*;

public class AppointmentNotifier {

    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void notifyObservers(String msg) {
        observers.forEach(o -> o.update(msg));
    }
}
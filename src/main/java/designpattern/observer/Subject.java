package designpattern.observer;

import java.util.ArrayList;
import java.util.List;


public class Subject implements ISubject {

    private final List<IObserver> observers = new ArrayList<>();

    private String productName;
    private int productPrice;
    private String availability;

    public Subject(String productName, int productPrice, String availability) {
        this.productName = productName;
        this.productPrice = productPrice;
        this.availability = availability;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
        System.out.println("Availability changed. New state: " + availability);
        notifyObservers();
    }

    @Override
    public void registerObserver(IObserver observer) {
        observers.add(observer);
        if (observer instanceof ConcreteObserver concreteObserver) {
            System.out.println("Observer Added : " + concreteObserver.getUserName());
        }
    }

    @Override
    public void removeObserver(IObserver observer) {
        observers.remove(observer);
        if (observer instanceof ConcreteObserver concreteObserver) {
            System.out.println("Observer Removed : " + concreteObserver.getUserName());
        }
    }

    @Override
    public void notifyObservers() {
        System.out.println();
        System.out.println("Product Name : " + productName +
                ", product Price : " + productPrice +
                " is now " + availability + ". Notifying all registered users...");
        System.out.println();

        for (IObserver observer : observers) {
            observer.update(availability);
        }
    }
}

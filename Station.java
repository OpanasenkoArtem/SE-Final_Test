package Final_Test;

import java.util.ArrayList;
import java.util.List;

public class Station implements Interface {
    private String currentWeather;
    private List<Observer> observers = new ArrayList<>();

    public void setWeather(String newWeather) {
        this.currentWeather = newWeather;
        System.out.println("\nStation: New data received (" + newWeather + "). Notifying observers");
        notifyObservers();
    }

    @Override
    public String getData() {
        System.out.println("RealSubject: Fetching data from remote sensor");
        return currentWeather;
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(currentWeather);
        }
    }
}
package Final_Test;

public interface Interface {
    String getData();
    void registerObserver(Observer o);
    void removeObserver(Observer o);
}

interface Observer {
    void update(String weatherData);
}
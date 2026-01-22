package Final_Test;

class Client implements Observer {
    private String name;

    public Client(String name) {
        this.name = name;
    }

    @Override
    public void update(String weatherData) {
        System.out.println("Client " + name + " received notification: " + weatherData);
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Station station = new Station();
        Proxy proxy = new Proxy(station);

        Client client1 = new Client("Android App");
        Client client2 = new Client("Web Dashboard");

        proxy.registerObserver(client1);
        proxy.registerObserver(client2);

        station.setWeather("Sunny, +25C");

        System.out.println("\nClient requests data 1st time");
        System.out.println("Data: " + proxy.getData());

        System.out.println("\nClient requests data 2nd time");
        System.out.println("Data: " + proxy.getData());

        Thread.sleep(6000);

        System.out.println("\nClient requests data after wait");
        System.out.println("Data: " + proxy.getData());
    }
}

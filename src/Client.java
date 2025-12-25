public class Client implements Observer {
    private String name;

    public Client(String name) {
        this.name = name;
    }

    @Override
    public void update(String weatherData) {
        System.out.println(" -> Користувач " + name + " отримав данні: " + weatherData);
    }
}
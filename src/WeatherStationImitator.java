import java.util.ArrayList;
import java.util.List;

public class WeatherStationImitator implements WeatherService, Subject {
    private String currentWeather;
    private List<Observer> observers;

    public WeatherStationImitator() {
        this.observers = new ArrayList<>();
        this.currentWeather = "Сонячно, +20°C";
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
        System.out.println("Система: Користувач " + o + " підписався на сповіщення.");
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
        System.out.println("Система: Користувач " + o + " відписався.");
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(currentWeather);
        }
    }

    public void setWeather(String newWeather) {
        System.out.println("\n>> ДАТЧИКИ: Погода змінилася на: " + newWeather);
        this.currentWeather = newWeather;
        notifyObservers();
    }

    @Override
    public String getWeatherRequest() {
        System.out.println("   [RealStation]: Звернення до віддаленого сервера за даними...");
        return currentWeather;
    }
}
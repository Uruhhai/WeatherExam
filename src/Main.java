public class Main {
    public static void main(String[] args) throws InterruptedException {

        WeatherStationImitator station = new WeatherStationImitator();
        WeatherProxy proxy = new WeatherProxy(station);

        Client phoneApp = new Client("SamsungWeather");
        Client desktopApp = new Client("DesktopWeather");

        System.out.println("=== КРОК 1: Початкова погода ===");
        System.out.println("Поточна погода: " + station.getWeatherRequest());

        System.out.println("\n=== КРОК 2: Підписка користувачів ===");
        station.registerObserver(phoneApp);
        station.registerObserver(desktopApp);

        System.out.println("\n=== КРОК 3: Зміна погоди ===");
        station.setWeather("Хмарно, +16°C");

        System.out.println("\n=== КРОК 3.5: Ініціалізація кешу Proxy ===");
        System.out.println("Proxy кешує: " + proxy.getWeatherRequest());

        System.out.println("\n=== КРОК 4: Видалення одного користувача ===");
        station.removeObserver(desktopApp);

        System.out.println("\n=== КРОК 5: Запит погоди через Proxy (з кешу) ===");
        System.out.println("Proxy запит: " + proxy.getWeatherRequest());

        System.out.println("\n=== КРОК 6: Додаємо користувача назад ===");
        station.registerObserver(desktopApp);

        System.out.println("\n... Очікуємо 11 секунд (кеш Proxy застаріває) ...");
        Thread.sleep(11000);

        station.setWeather("Сонячно, +22°C");

        System.out.println("\n=== КРОК 7: Proxy оновлює кеш + Observer отримують нову погоду ===");
        System.out.println("Proxy запит після TTL: " + proxy.getWeatherRequest());
    }
}

public class WeatherProxy implements WeatherService {
    private WeatherStationImitator stationImitator;
    private String cachedWeather;
    private long lastFetchTime;

    private static final long CACHE_TTL = 10000;

    public WeatherProxy(WeatherStationImitator imitator) {
        this.stationImitator = imitator;
    }

    @Override
    public String getWeatherRequest() {
        long currentTime = System.currentTimeMillis();

        if (cachedWeather == null || (currentTime - lastFetchTime) > CACHE_TTL) {
            System.out.println("   [Proxy]: Кеш застарів. Оновлюємо дані...");
            cachedWeather = stationImitator.getWeatherRequest();
            lastFetchTime = currentTime;
        } else {
            System.out.println("   [Proxy]: Повертаємо дані з кешу (економія ресурсів).");
        }

        return cachedWeather;
    }
}
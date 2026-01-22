package Final_Test;

public class Proxy implements Interface {
    private Station realStation;
    private String cachedData;
    private long lastCacheTime;
    private static final long CACHE_LIFETIME = 5000;

    public Proxy(Station realStation) {
        this.realStation = realStation;
    }

    @Override
    public String getData() {
        long currentTime = System.currentTimeMillis();

        if (cachedData != null && (currentTime - lastCacheTime < CACHE_LIFETIME)) {
            System.out.println("Proxy: Returning cached data (saving resources).");
            return cachedData;
        }

        System.out.println("Proxy: Cache expired. Refreshing data");
        cachedData = realStation.getData();
        lastCacheTime = currentTime;
        return cachedData;
    }

    @Override
    public void registerObserver(Observer o) {
        realStation.registerObserver(o);
    }

    @Override
    public void removeObserver(Observer o) {
        realStation.removeObserver(o);
    }
}
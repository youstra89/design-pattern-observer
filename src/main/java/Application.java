public class Application {
    public static void main(String[] args) {
        WeatherObservable observable = new WeatherObservable();
        observable.subscribe(new HouseObserverImpl());
        observable.subscribe(new CarObserverImpl());
        observable.setMeasurements(20, 65, 30.4f);
    }
}

import java.util.ArrayList;
import java.util.List;

public class WeatherObservable implements Observable {
    List<Observer> observers = new ArrayList<>();

    int temperature;
    int humidity;
    int pressure;

    @Override
    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {

    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(temperature, humidity, pressure);
        }
    }

    public List<Observer> getObservers() {
        return observers;
    }

    public void setObservers(List<Observer> observers) {
        this.observers = observers;
    }

    public int getTemperature() {
        return temperature;
    }

    public int getHumidity() {
        return humidity;
    }

    public int getPressure() {
        return pressure;
    }

    public void setMeasurements(int i, int i1, float v) {
        this.temperature = i;
        this.humidity = i1;
        this.pressure = (int) v;
        notifyObservers();
    }
}

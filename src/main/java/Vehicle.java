import java.util.List;
import java.util.ArrayList;
public abstract class Vehicle<T extends Human> {
    private final int maxSeats;
    protected List<T> passengers = new ArrayList<>();

    public Vehicle(int maxSeats) {
        this.maxSeats = maxSeats;
    }

    public int getMaxSeats() {
        return maxSeats;
    }

    public int getOccupiedSeats() {
        return passengers.size();  // КІЛЬКІСТЬ ПАСАЖИРІВ !!!
    }

    public void addPassenger(T p) {
        if (passengers.size() >= maxSeats)
            throw new RuntimeException("Немає вільних місць!");

        passengers.add(p);
    }

    public void removePassenger(T p) {
        if (!passengers.remove(p))
            throw new RuntimeException("Цей пасажир не знаходиться у транспорті!");
    }

    public List<T> getPassengers() {
        return passengers;
    }
}

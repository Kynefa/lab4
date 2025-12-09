import java.util.ArrayList;
import java.util.List;

public class Road {
    public List<Vehicle<?>> carsInRoad = new ArrayList<>();

    public int getCountOfHumans() {
        int count = 0;
        for (Vehicle<?> v : carsInRoad) {
            count += v.getOccupiedSeats();  // тільки зайняті місця
        }
        return count;
    }

    public void addCarToRoad(Vehicle<?> car) {
        carsInRoad.add(car);
    }
}
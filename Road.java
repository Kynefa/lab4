import java.util.ArrayList;
import java.util.List;

public class Road {
    public List<Vehicle<? extends Human>> carsInRoad = new ArrayList<>();

    public void addCarToRoad(Vehicle<? extends Human> car) {
        carsInRoad.add(car);
    }

    public int getCountOfHumans() {
        int sum = 0;
        for (Vehicle<? extends Human> v : carsInRoad) {
            sum += v.getOccupiedSeats();
        }
        return sum;
    }
}

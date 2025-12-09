import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RoadTest {

    @Test
    public void testCountHumans() {
        Bus b = new Bus(3);
        b.addPassenger(new Passenger());
        b.addPassenger(new Policeman());

        Taxi t = new Taxi(1);
        t.addPassenger(new Passenger());

        Road r = new Road();
        r.addCarToRoad(b);
        r.addCarToRoad(t);

        assertEquals(3, r.getCountOfHumans());
    }
}

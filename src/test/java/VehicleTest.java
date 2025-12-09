import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {

    @Test
    public void testAddPassenger() {
        Bus bus = new Bus(1);
        bus.addPassenger(new Passenger());
        assertEquals(1, bus.getOccupiedSeats());
    }

    @Test
    public void testNoFreeSeats() {
        Bus bus = new Bus(1);
        bus.addPassenger(new Passenger());

        assertThrows(RuntimeException.class, () -> {
            bus.addPassenger(new Policeman());
        });
    }
}

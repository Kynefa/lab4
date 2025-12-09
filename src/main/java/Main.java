public class Main {
    public static void main(String[] args) {

        Bus bus = new Bus(3);
        bus.addPassenger(new Passenger());
        bus.addPassenger(new Policeman());

        Taxi taxi = new Taxi(2);
        taxi.addPassenger(new Passenger());

        FireTruck ft = new FireTruck(2);
        ft.addPassenger(new Firefighter());

        Road road = new Road();
        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(ft);

        System.out.println("Людей на дорозі: " + road.getCountOfHumans());
    }
}

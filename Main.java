public class Main {
    public static void main(String[] args) {

        Road road = new Road();

        Bus bus = new Bus(50);
        bus.addPassenger(new Passenger());
        bus.addPassenger(new Policeman());
        bus.addPassenger(new Firefighter());

        Taxi taxi = new Taxi(4);
        taxi.addPassenger(new Passenger());

        FireTruck fireTruck = new FireTruck(2);
        fireTruck.addPassenger(new Firefighter());

        PoliceCar policeCar = new PoliceCar(2);
        policeCar.addPassenger(new Policeman());

        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);

        System.out.println("Людей на дорозі: " + road.getCountOfHumans());
    }
}

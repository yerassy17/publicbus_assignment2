public class ElectricBus extends Bus {

    private int battery;

    public ElectricBus(String number, int capacity, String route, int battery) {
        super(number, capacity, route);
        this.battery = battery;
    }

    @Override
    public String toString() {
        return "ElectricBus { number='" + number + "', capacity=" + capacity + ", battery=" + battery + "% }";
    }
}

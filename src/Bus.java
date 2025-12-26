import java.util.Objects;

public class Bus extends Transport {

    private String route;

    public Bus(String number, int capacity, String route) {
        super(number, capacity);
        this.route = route;
    }

    @Override
    public void printInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Bus { number='" + number + "', capacity=" + capacity + ", route='" + route + "' }";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Bus)) return false;
        Bus bus = (Bus) o;
        return number.equals(bus.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }
}

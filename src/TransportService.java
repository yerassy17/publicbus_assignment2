import java.util.*;

public class TransportService {

    private List<Transport> transports = new ArrayList<>();

    public void addTransport(Transport t) {
        transports.add(t);
    }

    public Transport findByNumber(String number) {
        for (Transport t : transports) {
            if (t.getNumber().equals(number)) {
                return t;
            }
        }
        return null;
    }

    public List<Transport> getOnlyElectric() {
        List<Transport> result = new ArrayList<>();
        for (Transport t : transports) {
            if (t instanceof ElectricBus) {
                result.add(t);
            }
        }
        return result;
    }

    public void sortByCapacity() {
        transports.sort(Comparator.comparingInt(Transport::getCapacity));
    }

    public void printAll() {
        for (Transport t : transports) {
            t.printInfo();
        }
    }
}

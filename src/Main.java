public class Main {
    public static void main(String[] args) {

        TransportService service = new TransportService();

        service.addTransport(new Bus("B1", 40, "Route 1"));
        service.addTransport(new ElectricBus("E1", 50, "Green Route", 80));
        service.addTransport(new Bus("B2", 30, "Route 2"));

        service.printAll();

        service.sortByCapacity();
        service.printAll();

        for (Transport t : service.getOnlyElectric()) {
            System.out.println(t);
        }

        System.out.println(service.findByNumber("E1"));
    }
}

public abstract class Transport {

    protected String number;
    protected int capacity;

    public Transport(String number, int capacity) {
        this.number = number;
        this.capacity = capacity;
    }

    public String getNumber() {
        return number;
    }

    public int getCapacity() {
        return capacity;
    }

    public abstract void printInfo();
}

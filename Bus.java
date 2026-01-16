public class Bus {
    private int busId;
    private String busNumber;
    private int capacity;
    private String route;

    public Bus(String busNumber, int capacity, String route) {
        this.busNumber = busNumber;
        this.capacity = capacity;
        this.route = route;
    }

    public int getBusId() { return busId; }
    public String getBusNumber() { return busNumber; }
    public int getCapacity() { return capacity; }
    public String getRoute() { return route; }
}
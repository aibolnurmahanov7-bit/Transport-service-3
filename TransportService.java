public class TransportService {
    private int serviceId;
    private String serviceName;
    private String city;

    public TransportService(String serviceName, String city) {
        this.serviceName = serviceName;
        this.city = city;
    }

    public String getServiceName() { return serviceName; }
    public String getCity() { return city; }
}
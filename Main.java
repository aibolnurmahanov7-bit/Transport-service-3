public class Main {

    public static void main(String[] args) throws Exception {

        BusDAO busDAO = new BusDAO();
        CommuterDAO commuterDAO = new CommuterDAO();
        TransportServiceDAO serviceDAO = new TransportServiceDAO();

        busDAO.addBus(new Bus("A12", 50, "Center - North"));
        busDAO.getAllBuses();
        busDAO.updateCapacity("A12", 60);
        busDAO.deleteBus("A12");

        commuterDAO.addCommuter(
                new Commuter("Ali Khan", "ali@mail.com")
        );

        serviceDAO.addService(
                new TransportService("City Transport", "Astana")
        );
    }
}
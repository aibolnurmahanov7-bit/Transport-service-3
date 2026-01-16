import java.sql.*;

public class TransportServiceDAO {

    public void addService(TransportService service) throws SQLException {
        String sql =
                "INSERT INTO transport_service (service_name, city) VALUES (?, ?)";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, service.getServiceName());
        ps.setString(2, service.getCity());
        ps.executeUpdate();
        conn.close();
    }
}
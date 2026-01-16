import java.sql.*;

public class BusDAO {

    public void addBus(Bus bus) throws SQLException {
        String sql =
                "INSERT INTO bus (bus_number, capacity, route) VALUES (?, ?, ?)";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, bus.getBusNumber());
        ps.setInt(2, bus.getCapacity());
        ps.setString(3, bus.getRoute());

        ps.executeUpdate();
        conn.close();
    }

    public void getAllBuses() throws SQLException {
        String sql = "SELECT * FROM bus";
        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println(
                    rs.getInt("bus_id") + " | " +
                            rs.getString("bus_number") + " | " +
                            rs.getInt("capacity") + " | " +
                            rs.getString("route")
            );
        }
        conn.close();
    }

    public void updateCapacity(String busNumber, int capacity)
            throws SQLException {

        String sql =
                "UPDATE bus SET capacity = ? WHERE bus_number = ?";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, capacity);
        ps.setString(2, busNumber);
        ps.executeUpdate();

        conn.close();
    }

    public void deleteBus(String busNumber) throws SQLException {
        String sql = "DELETE FROM bus WHERE bus_number = ?";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, busNumber);
        ps.executeUpdate();
        conn.close();
    }
}
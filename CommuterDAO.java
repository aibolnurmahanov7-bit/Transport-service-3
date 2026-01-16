import java.sql.*;

public class CommuterDAO {

    public void addCommuter(Commuter commuter) throws SQLException {
        String sql =
                "INSERT INTO commuter (full_name, email) VALUES (?, ?)";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, commuter.getFullName());
        ps.setString(2, commuter.getEmail());
        ps.executeUpdate();
        conn.close();
    }
}
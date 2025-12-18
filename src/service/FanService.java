package service;

import model.Fan;
import db.DBConnection;

import java.sql.*;
import java.util.ArrayList;

public class FanService {

    // Save fan to MariaDB table 'fans'
    public void saveFan(Fan fan) {
        String sql = "INSERT INTO fans(fan_name, team_name, p1, p2, p3) VALUES(?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, fan.getFanName());
            pst.setString(2, fan.getTeamName());
            pst.setInt(3, fan.getP1());
            pst.setInt(4, fan.getP2());
            pst.setInt(5, fan.getP3());

            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Fan saved successfully to database.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Retrieve all fans from MariaDB table 'fans'
    public ArrayList<Fan> getAllFans() {
        ArrayList<Fan> fans = new ArrayList<>();
        String sql = "SELECT * FROM fans";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Fan f = new Fan(
                        rs.getString("fan_name"),
                        rs.getString("team_name"),
                        rs.getInt("p1"),
                        rs.getInt("p2"),
                        rs.getInt("p3")
                );
                fans.add(f);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return fans;
    }
}

package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import DBConnection.DBConnection;
import Model.Landlord;

public class LandlordDAO {

	public void addLandlord(Landlord l) {
        try {
            String q = "INSERT INTO landlord(name, phone) VALUES(?, ?)";
            PreparedStatement ps = DBConnection.getConnection().prepareStatement(q);
            ps.setString(1, l.getName());
            ps.setString(2, l.getPhone());
            ps.executeUpdate();
            System.out.println("Landlord added successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public void listLandlords() {
        try {
            String q = "SELECT * FROM landlord";
            ResultSet rs = DBConnection.getConnection().createStatement().executeQuery(q);

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                                   rs.getString("name") + " | " +
                                   rs.getString("phone"));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

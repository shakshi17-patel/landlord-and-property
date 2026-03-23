package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import DBConnection.DBConnection;
import Model.Property;

public class PropertyDAO {
	
	public void addProperty(Property p) {
        try {
            String q = "INSERT INTO property(landlord_id, address, type, rent, status) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = DBConnection.getConnection().prepareStatement(q);
            ps.setInt(1, p.getLandlordId());
            ps.setString(2, p.getAddress());
            ps.setString(3, p.getType());
            ps.setDouble(4, p.getRent());
            ps.setString(5, p.getStatus());
            ps.executeUpdate();
            System.out.println("Property added successfully!");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void listProperties() {
        try {
            String q = "SELECT * FROM property";
            ResultSet rs = DBConnection.getConnection().createStatement().executeQuery(q);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id")+" | "+
                        rs.getString("address")+" | "+
                        rs.getString("type")+" | "+
                        rs.getDouble("rent")+" | "+
                        rs.getString("status")
                );
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

}

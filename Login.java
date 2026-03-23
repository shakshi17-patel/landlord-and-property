package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import DBConnection.DBConnection;

public class Login {

    public boolean login(String user, String pass) {
        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Database Connection Failed!");
            return false;
        }

        String q = "SELECT * FROM users WHERE username=? AND password=?";

        try {
            for (int i = 0; i < 3; i++) {

                PreparedStatement ps = con.prepareStatement(q);
                ps.setString(1, user);
                ps.setString(2, pass);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    return true;  // login success
                }
            }
        } catch (Exception e) {
            System.out.println("Login Error: " + e);
        }

        return false; // login failed after 3 attempts
    }
}

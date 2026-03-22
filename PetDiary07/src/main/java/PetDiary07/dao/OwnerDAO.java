package PetDiary07.dao;

import java.sql.*;

import PetDiary07.entity.Owner;
import PetDiary07.util.DBConnection;

public class OwnerDAO {

	public void addOwner(Owner o) {
	    String sql = "INSERT INTO owner(name, phone, address) VALUES(?,?,?)";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, o.getName());
	        ps.setString(2, o.getPhone());
	        ps.setString(3, o.getAddress());

	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
    public void updateOwner(int id, String phone) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE owner SET phone=? WHERE id=?")) {

            ps.setString(1, phone);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Owner Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewOwners() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM owner")) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("phone")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
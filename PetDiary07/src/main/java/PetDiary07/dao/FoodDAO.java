package PetDiary07.dao;

import java.sql.*;

import PetDiary07.entity.Food;
import PetDiary07.util.DBConnection;

public class FoodDAO {

    public void addFood(Food f) {

        String sql = "INSERT INTO food(pet_id,quantity,feeding_time,notes) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, f.getPetId());
            ps.setString(2, f.getQuantity());
            ps.setString(3, f.getFeedingTime());
            ps.setString(4, f.getNotes());

            ps.executeUpdate();
            System.out.println("Food Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewFood() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM food")) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("pet_id") + " | " +
                        rs.getString("quantity") + " | " +
                        rs.getString("feeding_time")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
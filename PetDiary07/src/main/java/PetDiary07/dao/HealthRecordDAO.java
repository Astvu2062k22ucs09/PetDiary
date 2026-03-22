package PetDiary07.dao;

import java.sql.*;

import PetDiary07.entity.HealthRecord;
import PetDiary07.util.DBConnection;

public class HealthRecordDAO {

    public void addRecord(HealthRecord h) {

        String sql = "INSERT INTO health_record(pet_id,notes,last_visit) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, h.getPetId());
            ps.setString(2, h.getNotes());
            ps.setString(3, h.getLastVisit());

            ps.executeUpdate();
            System.out.println("Health Record Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewRecords() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM health_record")) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("pet_id") + " | " +
                        rs.getString("notes") + " | " +
                        rs.getString("last_visit")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
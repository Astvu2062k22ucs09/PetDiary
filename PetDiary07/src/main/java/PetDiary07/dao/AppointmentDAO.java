package PetDiary07.dao;

import java.sql.*;

import PetDiary07.entity.Appointment;
import PetDiary07.util.DBConnection;

public class AppointmentDAO {

    public void addAppointment(Appointment a) {

        String sql = "INSERT INTO appointment(pet_id,visit_date,reason,treatment) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, a.getPetId());
            ps.setString(2, a.getVisitDate());
            ps.setString(3, a.getReason());
            ps.setString(4, a.getTreatment());

            ps.executeUpdate();
            System.out.println("Appointment Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewAppointment() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM appointment")) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("pet_id") + " | " +
                        rs.getString("visit_date") + " | " +
                        rs.getString("reason")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewAppointments() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM appointment");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("pet_name") + " | " +
                    rs.getString("visit_date") + " | " +
                    rs.getString("reason")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void vaccinationAlert() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM appointment")) {

            System.out.println("\n=== VACCINATION ALERTS ===");

            while (rs.next()) {
                System.out.println(
                        "Pet ID: " + rs.getInt("pet_id") +
                        " | Date: " + rs.getString("visit_date")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
package PetDiary07.dao;

import java.sql.*;

import PetDiary07.entity.Pet;
import PetDiary07.util.DBConnection;

public class PetDAO {

	public void addPet(Pet p) {

	    String sql = "INSERT INTO pet(id, name, type, breed, age, owner_id) VALUES(?,?,?,?,?,?)";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, p.getId());
	        ps.setString(2, p.getName());
	        ps.setString(3, p.getType());
	        ps.setString(4, p.getBreed());
	        ps.setInt(5, p.getAge());
	        ps.setInt(6, p.getOwnerId());

	        ps.executeUpdate();
	        System.out.println("Pet Added Successfully");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	// DELETE
	public void deletePet(int id) {
	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement("DELETE FROM pet WHERE id=?")) {

	        ps.setInt(1, id);
	        ps.executeUpdate();
	        System.out.println("Pet Deleted");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	// SEARCH BY ID
	public void searchById(int id) {
	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement("SELECT * FROM pet WHERE id=?")) {

	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            System.out.println(rs.getInt("id") + " " + rs.getString("name"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	// SEARCH BY NAME
	public void searchByName(String name) {
	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement("SELECT * FROM pet WHERE name=?")) {

	        ps.setString(1, name);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            System.out.println(rs.getInt("id") + " " + rs.getString("name"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
    public void viewPets() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM pet")) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("breed") + " | " +
                        rs.getInt("age")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updatePet(int id, String name, int age) {
        String sql = "UPDATE pet SET name=?, age=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setInt(3, id);

            ps.executeUpdate();
            System.out.println("Pet Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchPetByName(String name) {
        String sql = "SELECT * FROM pet WHERE name=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("breed")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // UPDATE PET
    
    // ⭐ FULL DETAILS (JOIN ALL TABLES)
    public void viewFullPetDetails(int id) {

        String sql = "SELECT p.name, p.breed, p.age, " +
                     "o.name AS owner, o.phone, o.address, " +
                     "f.quantity, f.feeding_time, " +
                     "a.visit_date, a.reason, " +
                     "h.notes " +
                     "FROM pet p " +
                     "LEFT JOIN owner o ON p.owner_id=o.id " +
                     "LEFT JOIN food f ON p.id=f.pet_id " +
                     "LEFT JOIN appointment a ON p.id=a.pet_id " +
                     "LEFT JOIN health_record h ON p.id=h.pet_id " +
                     "WHERE p.id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("\n=== FULL PET DETAILS ===");

                System.out.println("Pet Name: " + rs.getString("name"));
                System.out.println("Breed: " + rs.getString("breed"));
                System.out.println("Age: " + rs.getInt("age"));

                System.out.println("\nOwner: " + rs.getString("owner"));
                System.out.println("Phone: " + rs.getString("phone"));

                System.out.println("\nFood: " + rs.getString("quantity"));
                System.out.println("Time: " + rs.getString("feeding_time"));

                System.out.println("\nVisit: " + rs.getString("visit_date"));
                System.out.println("Reason: " + rs.getString("reason"));

                System.out.println("\nHealth Note: " + rs.getString("notes"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
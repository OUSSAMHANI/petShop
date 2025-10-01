package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import beans.Pet;
public class PetDAO {
	  // Récupère tous les animaux de compagnie depuis la base de données
	  public List<Pet> fetchAllPets() throws SQLException {
	    List<Pet> pets = new ArrayList<Pet>();

	    Connection connection = ConnectionBD.getConnection();
	    try {
	      PreparedStatement ps = connection.prepareStatement("SELECT * FROM pets");
	      ResultSet rs = ps.executeQuery();
	      while (rs.next()) {
	        Pet pet = new Pet();
	        pet.setId(rs.getInt("id")); 
	        pet.setDescription(rs.getString("description"));  
	        pet.setCategoryId(rs.getInt("category_id"));  
	        pet.setImages(rs.getString("images")); 
	        pet.setStatus(rs.getString("status")); 
	        pet.setPrice(rs.getDouble("price"));  
	        pet.setName(rs.getString("name"));  

	        pets.add(pet);
	      }
	      ps.close();

	    } catch (SQLException e) {
	      e.printStackTrace();
	    }
	    return pets;
	  }
	  
	  public Pet findPetById(int petId) throws SQLException {
	        Pet pet = null;
	        Connection connection = ConnectionBD.getConnection();
	        
	        String query = "SELECT * FROM pets WHERE id = ?";
	        
	        try (PreparedStatement ps = connection.prepareStatement(query)) {
	            ps.setInt(1, petId);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    pet = new Pet();
	                    pet.setId(rs.getInt("id")); 
	                    pet.setDescription(rs.getString("description"));  
	                    pet.setCategoryId(rs.getInt("category_id"));  
	                    pet.setImages(rs.getString("images")); 
	                    pet.setStatus(rs.getString("status")); 
	                    pet.setPrice(rs.getDouble("price"));  
	                    pet.setName(rs.getString("name"));  
	                }
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        } finally {
	            connection.close();
	        }
	        return pet;
	    }
}

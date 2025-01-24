package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import beans.PetCategory;

public class PetCategoryDAO {

	  public List<PetCategory> fetchAllCategories() throws SQLException {

	    List<PetCategory> categories = new ArrayList<PetCategory>();

	    Connection connection = ConnectionBD.getConnection();
	    try {
	      PreparedStatement ps = connection.prepareStatement("SELECT * FROM pet_categories");
	      ResultSet rs = ps.executeQuery();

	      while (rs.next()) {
	    	  PetCategory category = new PetCategory();

	        category.setId(rs.getInt("id")); 
	        category.setNameCategory(rs.getString("name"));

	        categories.add(category);
	      }
	      ps.close();

	    } catch (SQLException e) {
	      e.printStackTrace();
	    }
	    return categories;
}
}

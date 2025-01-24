package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import beans.Orders;

public class OdersDAO {
	  // Récupère toutes les commandes de la base de données
	  public List<Orders> fetchAllOrders() throws SQLException {
	    List<Orders> orders = new ArrayList<Orders>();

	    Connection connection = ConnectionBD.getConnection();
	    try {
	      PreparedStatement ps = connection.prepareStatement("SELECT * FROM orders");
	      ResultSet rs = ps.executeQuery();

	      while (rs.next()) {
	        Orders order = new Orders();
	        
	        order.setId(rs.getInt("id"));
	        order.setUserId(rs.getInt("user_id"));
	        order.setPetId(rs.getInt("pet_id"));

	        orders.add(order);
	      }
	      ps.close();

	    } catch (SQLException e) {
	      e.printStackTrace();
	    }
	    return orders;
	  }

	  public void addOrder(int userId, int petId) throws SQLException {
	    Connection connection = ConnectionBD.getConnection();
	    try {
	      PreparedStatement ps = connection.prepareStatement("INSERT INTO orders (user_id, pet_id) VALUES (?, ?)");

	      ps.setInt(1, userId);
	      ps.setInt(2, petId);

	      ps.executeUpdate();
	      
	      System.out.println("Commande insérée avec succès !");
	      ps.close();

	    } catch (SQLException e) {
	      e.printStackTrace();
	    }
	  }
	}


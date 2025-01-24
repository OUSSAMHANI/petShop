package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import beans.Users;
public class UsersDAO {
	 // methode pour enregistrer un nouvel user
    public Users saveUser(Users user) throws SQLException {
        Connection connection = ConnectionBD.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement("INSERT INTO users (name, passwd, email_address, phone_number, company_name, address) VALUES (?,?,?,?,?,?)");
            ps.setString(1, user.getName());  
            ps.setString(2, user.getPasswd());  
            ps.setString(3, user.getEmailAddress());  
            ps.setString(4, user.getPhoneNumber());  
            ps.setString(5, user.getCompanyName());  
            ps.setString(6, user.getAddress()); 
            ps.executeUpdate();

            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    // Methode pour verifier l'autntification d'un user
    public int authenticateUser(String name, String passwd) throws SQLException {
        int userId = -1;
        Connection connection = ConnectionBD.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement("SELECT id FROM users WHERE name = ? AND passwd = ?");
            ps.setString(1, name);  
            ps.setString(2, passwd); 

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                userId = rs.getInt("id");  
            }
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return userId;
    }

    // Méthode pour récupérer le nom d'un utilisateur par son ID
    public String getUserNameById(int id) throws SQLException {
        String userName = "";
        Connection connection = ConnectionBD.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement("SELECT name FROM users WHERE id = ?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                userName = rs.getString("name"); 
            }
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return userName;
    }

}

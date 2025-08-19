/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Database;

import Model.User;
import com.mysql.jdbc.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javax.swing.JOptionPane;

public class UserDatabaseHandler {

    //استراجع البيانات من قاعدة البيانات وتخزينها فيObservableList 
    public static ObservableList<User> getUserData() {
        Connection conn = DatabaseConnection.getInstance();
        ObservableList<User> tempUsers = FXCollections.observableArrayList();

        try {
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(" select * from users");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tempUsers.add(new User(rs.getInt("id"), rs.getString("fullName"), rs.getString("username"), rs.getString("password"), rs.getString("email"), rs.getString("phone"), rs.getString("role"), rs.getString("profileImagePath")));
            }
        } catch (SQLException ex) {
            Logger.getLogger(UserDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return tempUsers;
    }

    public static void AddUser(User user) {
        Connection conn = DatabaseConnection.getInstance();

        try {
            String query = "insert into users(fullName,username,password,email,phone,role,profileImagePath) VALUES(?,?,?,?,?,?,?)";
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);
            ps.setString(1, user.getFullName());
            ps.setString(2, user.getUserName());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getPhone());
            ps.setString(6, user.getRole());
            ps.setString(7, user.getProfileImagePath());
            ps.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "AddUser Faild:" +ex.getMessage());

            Logger.getLogger(UserDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static void UpdateUser(User user) {
        Connection conn = DatabaseConnection.getInstance();

        try {
            String query = "update users set fullName ='" + user.getFullName() + "',username ='" + user.getUserName() + "',password='" + user.getPassword() + "',email='" + user.getEmail() + "',phone='" + user.getPhone() + "',role='" + user.getRole() + "',profileImagePath='" + user.getProfileImagePath() + "' where id='" + user.getId() + "'";
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);

            ps.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "UpdateUser Faild:" +ex.getMessage());

            Logger.getLogger(UserDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
     public static void DeleteUser(User user) {
        Connection conn = DatabaseConnection.getInstance();

        try {
            String query = " delete from users where id="+ user.getId();
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);

            ps.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "DeleteUser Faild:" +ex.getMessage());

            Logger.getLogger(UserDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}

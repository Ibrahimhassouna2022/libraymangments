/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Database;

import Model.Book;
import Model.BorrowBookDetaiels;
import Model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javax.swing.JOptionPane;

public class BorrowBookDetaielsHandler {

    //استراجع البيانات من قاعدة البيانات وتخزينها فيObservableList 
    public static ObservableList<BorrowBookDetaiels> getBookDetaielsData() {
        Connection conn = DatabaseConnection.getInstance();
        ObservableList<BorrowBookDetaiels> tempBorrowBookDetaiels = FXCollections.observableArrayList();

        try {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM borrowdetaiels");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tempBorrowBookDetaiels.add(new BorrowBookDetaiels(
                        rs.getInt("userId"),
                        rs.getString("userName"),
                        rs.getString("userImage"),
                        rs.getInt("BookId"),
                        rs.getString("bookTitle"),
                        rs.getString("bookImage"),
                        rs.getString("status")
                ));
            }
        } catch (SQLException ex) {
            Logger.getLogger(BorrowBookDetaielsHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return tempBorrowBookDetaiels;
    }

    public static void AddBookDetaiels(BorrowBookDetaiels borrowbookdetaiels) {
        Connection conn = DatabaseConnection.getInstance();

        try {
            String query = "INSERT INTO borrowdetaiels(userId, userName, userImage, BookId, bookTitle, bookImage, status) VALUES(?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, borrowbookdetaiels.getUserId());
            ps.setString(2, borrowbookdetaiels.getUserName());
            ps.setString(3, borrowbookdetaiels.getUserImage());
            ps.setInt(4, borrowbookdetaiels.getBookId());
            ps.setString(5, borrowbookdetaiels.getBookTitle());
            ps.setString(6, borrowbookdetaiels.getBookImage());
            ps.setString(7, borrowbookdetaiels.getStatus());

            ps.executeUpdate();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "AddBookDetaiels Faild: " + ex.getMessage());
            Logger.getLogger(BorrowBookDetaielsHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static void UpdateBookDetaiels(BorrowBookDetaiels borrowbookdetaiels) {
        Connection conn = DatabaseConnection.getInstance();

        try {
            String query = "UPDATE borrowdetaiels SET userId = ?, userName = ?, userImage = ?, BookId = ?, bookTitle = ?, bookImage = ?, status = ? WHERE userId = ? AND BookId = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, borrowbookdetaiels.getUserId());
            ps.setString(2, borrowbookdetaiels.getUserName());
            ps.setString(3, borrowbookdetaiels.getUserImage());
            ps.setInt(4, borrowbookdetaiels.getBookId());
            ps.setString(5, borrowbookdetaiels.getBookTitle());
            ps.setString(6, borrowbookdetaiels.getBookImage());
            ps.setString(7, borrowbookdetaiels.getStatus());
            ps.setInt(8, borrowbookdetaiels.getUserId());
            ps.setInt(9, borrowbookdetaiels.getBookId());

            ps.executeUpdate();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "UpdateBookDetaiels Faild: " + ex.getMessage());
            Logger.getLogger(BorrowBookDetaielsHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static void DeleteBookDetaiels(BorrowBookDetaiels borrowbookdetaiels) {
        Connection conn = DatabaseConnection.getInstance();

        try {
            String query = "DELETE FROM borrowdetaiels WHERE userId = ? AND BookId = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, borrowbookdetaiels.getUserId());
            ps.setInt(2, borrowbookdetaiels.getBookId());

            ps.executeUpdate();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "DeleteBookDetaiels Faild: " + ex.getMessage());
            Logger.getLogger(BorrowBookDetaielsHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}

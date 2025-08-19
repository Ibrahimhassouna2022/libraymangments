/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Database;

import Model.Book;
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

public class BookDatabaseHandler {

    //استراجع البيانات من قاعدة البيانات وتخزينها فيObservableList 
    public static ObservableList<Book> getBookData() {
        Connection conn = DatabaseConnection.getInstance();
        ObservableList<Book> tempBook = FXCollections.observableArrayList();

        try {
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(" select * from book");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tempBook.add( new Book (rs.getInt("id"), rs.getString("Title"), rs.getString("Author"), rs.getString("Catgeory"), rs.getString("Isban"), rs.getString("PublidhDate"), rs.getString("language"),rs.getInt("PageCount"),rs.getInt("CopyCount"),rs.getString("publisher"), rs.getString("BookImagePath")));
            }
        } catch (SQLException ex) {
            Logger.getLogger(BookDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return tempBook;
    }

    public static void AddBook(Book book) {
        Connection conn = DatabaseConnection.getInstance();

        try {
            String query = "insert into book(Title,Author,Catgeory,Isban,PublidhDate,language,PageCount,CopyCount,publisher,BookImagePath) VALUES(?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCatgeory());
            ps.setString(4, book.getIsban());
            ps.setString(5, book.getPublidhDate());
            ps.setString(6, book.getLanguage());
             ps.setInt(7, book.getPageCount());
              ps.setInt(8, book.getCopyCount());
               ps.setString(9, book.getPublisher());
            ps.setString(10, book.getBookImagePath());
            ps.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "AddBook Faild:" +ex.getMessage());

            Logger.getLogger(BookDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static void UpdateBook(Book book) {
        Connection conn = DatabaseConnection.getInstance();

        try {
            String query = "update book set Title ='" + book.getTitle() + "',Author ='" + book.getAuthor() + "',Catgeory='" + book.getCatgeory() + "',Isban='" + book.getIsban() + "',PublidhDate='" + book.getPublidhDate() + "',language='" + book.getLanguage() +"',PageCount='" + book.getPageCount()+"',CopyCount='" + book.getCopyCount()+"',publisher='" + book.getPublisher()+ "',BookImagePath='" + book.getBookImagePath()+ "' where id='" + book.getId() + "'";
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);

            ps.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "UpdateBook Faild:" +ex.getMessage());

            Logger.getLogger(BookDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
     public static void DeleteBook(Book book) {
        Connection conn = DatabaseConnection.getInstance();

        try {
            String query = " delete from book where id="+ book.getId();
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);

            ps.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "DeleteBook Faild:" +ex.getMessage());

            Logger.getLogger(BookDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}

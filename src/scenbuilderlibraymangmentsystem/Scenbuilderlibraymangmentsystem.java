/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package scenbuilderlibraymangmentsystem;

import Database.BookDatabaseHandler;
import Database.BorrowBookDetaielsHandler;
import Database.DatabaseConnection;
import Database.UserDatabaseHandler;
import Model.Book;
import Model.BorrowBook;
import Model.BorrowBookDetaiels;
import Model.User;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author hp8
 */
public class Scenbuilderlibraymangmentsystem extends Application {

    public static Stage loginStage = new Stage();
    public static Stage RegisterStage = new Stage();
    public static Stage AdminStage = new Stage();
    public static Stage UserStage = new Stage();
    public static Stage UserProfileStage = new Stage();
    public static Stage LibriranStage = new Stage();
    public static Stage CategaryMangmentStage = new Stage();
    
    public static Stage SubscribersMainStage = new Stage();
    public static Stage AdminsMainStage = new Stage();
    public static Stage LibriranMainStage = new Stage();
    public static Stage UserMainStage = new Stage();
    
     public static Stage BooksSubscribersMainStage = new Stage();
    public static Stage BorrowedMainStage = new Stage();
    public static Stage PendungMainStage = new Stage();
    public static Stage AprovedMainStage = new Stage();
    
    public static User Userlogin = null;
    public static ObservableList<User> Users = FXCollections.observableArrayList();
    public static ObservableList<String> Categories = FXCollections.observableArrayList();
    public static ObservableList<Book> books = FXCollections.observableArrayList();
    public static ObservableList<BorrowBook> borrowBooks = FXCollections.observableArrayList();
    public static ObservableList<BorrowBookDetaiels> borrowBookDetaiels = FXCollections.observableArrayList();
    

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/View/Login.fxml"));
        Scene loginScene = new Scene(root);
        SetStageData(loginStage, loginScene, "img1.jpg", "Login", 600, 150);
        loginStage.show();
        
        //------------------load Data
        Users.setAll(UserDatabaseHandler.getUserData());
        books.setAll(BookDatabaseHandler.getBookData());
        borrowBookDetaiels.setAll(BorrowBookDetaielsHandler.getBookDetaielsData());
    }

    public static void SetStageImageIcon(Stage s, String logo) {
        s.getIcons().add(new Image(Scenbuilderlibraymangmentsystem.class.getResourceAsStream("/images/" + logo)));

    }

    public static void SetStageData(Stage s, Scene sc, String logo, String STitle, int sx, int sy) {
        s.setScene(sc);
        s.setTitle(STitle);
        s.setX(sx);
        s.setY(sy);
        SetStageImageIcon(s, logo);
    }

    public static void main(String[] args) {
        Categories.add("Story");
        Categories.add("lang");
        launch(args);

    }

}

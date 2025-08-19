/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Database.BorrowBookDetaielsHandler;
import static Database.BorrowBookDetaielsHandler.DeleteBookDetaiels;
import Model.Book;
import Model.BorrowBookDetaiels;
import Model.User;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.AdminStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.AprovedMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.BooksSubscribersMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.BorrowedMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.LibriranStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.PendungMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.SetStageData;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.SubscribersMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.UserProfileStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.UserStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.Userlogin;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.Users;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.books;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.borrowBookDetaiels;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.loginStage;

/**
 * FXML Controller class
 *
 * @author hp
 */
public class LibriranDashoradController implements Initializable {

    @FXML
    private Label SidebareHome;
    @FXML
    private AnchorPane anchorePaneHome;
    @FXML
    private ImageView UserProfileImage;
    @FXML
    private Label UserProfileFullname;
    @FXML
    private Label SidebareBorrowBookMangments;
    @FXML
    private Label SidebareStatistics;
    @FXML
    private TableColumn<BorrowBookDetaiels, Integer> UserIDColumn;
    @FXML
    private TableColumn<BorrowBookDetaiels, String> UserNameColumn;
    @FXML
    private TableColumn<BorrowBookDetaiels, ImageView> UserimageViewColumn;
    @FXML
    private TableColumn<BorrowBookDetaiels, Integer> BookIdColumn;
    @FXML
    private TableColumn<BorrowBookDetaiels, String> BookTitleColumn;
    @FXML
    private TableColumn<BorrowBookDetaiels, ImageView> BookImageColumn;
    @FXML
    private TableColumn<BorrowBookDetaiels, Label> StatusBorrowColumn;
    @FXML
    private TableColumn<BorrowBookDetaiels, HBox> actionColumn;
    @FXML
    private AnchorPane anchorePaneBorrowBooksMangments;
    @FXML
    private AnchorPane anchorePaneStatisticsMangments;
    @FXML
    private ComboBox<String> FilterStatus;
    @FXML
    private TableView<BorrowBookDetaiels> TableViewBorrow;
    @FXML
    private Label SidebareLogut;
    @FXML
    private Label borrowedNumber;
    @FXML
    private Label pendingNumber;
    @FXML
    private Label aprovedNumber;
    @FXML
    private Label booksNumber;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        SidebareHome.getStyleClass().add("sidebare-label");
        SidebareBorrowBookMangments.getStyleClass().add("sidebare-label");
        SidebareStatistics.getStyleClass().add("sidebare-label");
        setSelectedSidebar(SidebareHome, anchorePaneHome);
        UserProfileImage.imageProperty().bind(
                Bindings.createObjectBinding(
                        () -> new Image(Userlogin.getProfileImagePath()), Userlogin.ProfileImagePathProperty()
                ));
        UserProfileFullname.textProperty().bind(Userlogin.FullNameProparty());

        //--------filterStatus
        FilterStatus.getItems().addAll("All", "pending", "Approved");

        //-----------------borrow table
        //set cell Date for UserTable
        UserIDColumn.setCellValueFactory(new PropertyValueFactory<>("userId"));
        UserNameColumn.setCellValueFactory(new PropertyValueFactory<>("userName"));
        BookIdColumn.setCellValueFactory(new PropertyValueFactory<>("BookId"));
        BookTitleColumn.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        //  StatusBorrowColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        //actionColumn.setCellValueFactory(new PropertyValueFactory<>(""));

        //------------label column
        StatusBorrowColumn.setCellValueFactory(cellData -> {
            String statusText = cellData.getValue().getStatus();
            Label borrowBookStatus = new Label(statusText);
            borrowBookStatus.getStyleClass().removeAll("Pending_borrowBookStatus", "Approved_borrowBookStatus");

            if (statusText.equals("pending")) {
                borrowBookStatus.getStyleClass().add("Pending_borrowBookStatus");
            }
            if (statusText.equals("Approved")) {
                borrowBookStatus.getStyleClass().add("Approved_borrowBookStatus");
            }
            return new SimpleObjectProperty<>(borrowBookStatus);
        });

        //-------------------images Coulmun
        UserimageViewColumn.setCellValueFactory(cellData -> {
            ImageView userImag1 = new ImageView(cellData.getValue().getUserImage());
            userImag1.setFitWidth(40);
            userImag1.setFitHeight(40);
            return new SimpleObjectProperty<>(userImag1);
        });

        BookImageColumn.setCellValueFactory(cellData -> {
            ImageView userImag2 = new ImageView(cellData.getValue().getBookImage());
            userImag2.setFitWidth(40);
            userImag2.setFitHeight(40);
            return new SimpleObjectProperty<>(userImag2);
        });

        //---------------------------------actionColumn
        actionColumn.setCellValueFactory(cellData -> {
            HBox hb = new HBox();
            hb.setAlignment(Pos.CENTER);
            hb.setSpacing(10);
            String statusText = cellData.getValue().getStatus();
            if (statusText.equals("pending")) {
                Button approvedBtn = new Button("Approve");
                Button rejectBtn = new Button("Reject");
                approvedBtn.getStyleClass().add("approvedBtn");
                rejectBtn.getStyleClass().add("rejectBtn");
                BorrowBookDetaiels bd = cellData.getValue();
                //--------------------------
                approvedBtn.setOnAction(e -> {
                    int indebd = borrowBookDetaiels.indexOf(bd);

                    boolean enoughCopy = ChangeBookCopyNumber(bd.getBookId());
                    if (!enoughCopy) {
                        Alert alert = new Alert(Alert.AlertType.ERROR, " no enoughCopy of book ");
                        alert.showAndWait();
                    } else {
                        bd.setStatus("Approved");
                        borrowBookDetaiels.set(indebd, bd);
                        BorrowBookDetaielsHandler.UpdateBookDetaiels(bd);
                        TableViewBorrow.refresh();
                    }
                });

                rejectBtn.setOnAction(e -> {
                    borrowBookDetaiels.remove(bd);
                    rejectBorrowRequest(bd);
                });
                hb.getChildren().addAll(approvedBtn, rejectBtn);
                hb.setSpacing(10);
            }

            if (statusText.equals("Approved")) {
                Button approvedBookBtn = new Button("Approve Book");
                approvedBookBtn.getStyleClass().add("approvedBookBtn");
                approvedBookBtn.setDisable(true);
                hb.getChildren().add(approvedBookBtn);
            }
            hb.setAlignment(Pos.CENTER);
            return new SimpleObjectProperty<>(hb);
        });

        TableViewBorrow.setItems(borrowBookDetaiels);

        
        filterBooksByStatus("All");

        calculateLibririnCounts();

    }

    public boolean ChangeBookCopyNumber(int bid) {
        boolean enoughCopy = false;
        for (Book b : books) {
            if (b.getId() == bid) {
                if (b.getCopyCount() > 0) {
                    enoughCopy = true;
                    b.setCopyCount(b.getCopyCount() - 1);
                }
            }
        }
        return enoughCopy;
    }

    @FXML
    private void ShowSidebareHome(MouseEvent event) {
        setSelectedSidebar(SidebareHome, anchorePaneHome);
    }

    @FXML
    private void ShowSidebareBorrowBookMangments(MouseEvent event) {
        setSelectedSidebar(SidebareBorrowBookMangments, anchorePaneBorrowBooksMangments);
    }

    @FXML
    private void ShowSidebareStatistics(MouseEvent event) {
        setSelectedSidebar(SidebareStatistics, anchorePaneStatisticsMangments);
    }

    public void setSelectedSidebar(Label selectedLabel, AnchorPane selectedAnchorPane) {
        SidebareHome.getStyleClass().remove("selected");
        SidebareBorrowBookMangments.getStyleClass().remove("selected");
        SidebareStatistics.getStyleClass().remove("selected");
        selectedLabel.getStyleClass().add("selected");

        //----------------------------
        anchorePaneHome.setVisible(false);
        anchorePaneBorrowBooksMangments.setVisible(false);
        anchorePaneStatisticsMangments.setVisible(false);
        selectedAnchorPane.setVisible(true);
    }

    @FXML
    private void Logout(MouseEvent event) {
        LibriranStage.close();
        loginStage.show();
    }

    @FXML
    private void ShowUserProfileStage(MouseEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("/View/UserProfile.fxml"));
        Scene UserProfileScene = new Scene(root);
        SetStageData(UserProfileStage, UserProfileScene, "img1.jpg", "UserProfile", 600, 250);
        LibriranStage.close();
        UserProfileStage.show();
    }

    @FXML
    private void StatusFilterTableData(ActionEvent event) {

        String status = FilterStatus.getValue();
        ObservableList<BorrowBookDetaiels> tempborrowBooksDetailes = FXCollections.observableArrayList();
        tempborrowBooksDetailes.clear();
        for (BorrowBookDetaiels bbd : borrowBookDetaiels) {
            if (status.equals("All")) {
                tempborrowBooksDetailes.add(bbd);
                continue;
            }
            if (bbd.getStatus().equals(status)) {
                tempborrowBooksDetailes.add(bbd);
            }
            TableViewBorrow.setItems(tempborrowBooksDetailes);
        }
    }

    @FXML
    private void SetSelectedBookToForm(MouseEvent event) {
    }

    @FXML
    private void ShowSidebareLougut(MouseEvent event) {
        LibriranStage.close();
        loginStage.show();
    }

    @FXML
    private void showBooksBorrowedStage(MouseEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/View/LibririanSubscribeDashorad.fxml"));
        Parent root = loader.load();
        LibriruanSubscribeDashoradController controller = loader.getController();
        controller.setBookStatus("All");  
        Scene bookSubscribeScene = new Scene(root);
        SetStageData(BooksSubscribersMainStage, bookSubscribeScene, "img1.jpg", "BorrowBook Statics", 600, 250);
        BooksSubscribersMainStage.show();  

        /*
        Parent root = FXMLLoader.load(getClass().getResource("/View/LibririanSubscribeDashorad.fxml"));
        Scene BookSubscribeScene = new Scene(root);
        SetStageData(BooksSubscribersMainStage, BookSubscribeScene, "img1.jpg", " BorrowBook Statics", 600, 250);
        AdminStage.close();
        BooksSubscribersMainStage.show();
         */
    }

    @FXML
    private void showBooksPendingStage(MouseEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/View/LibririanSubscribeDashorad.fxml"));
        Parent root = loader.load();
        LibriruanSubscribeDashoradController controller = loader.getController();
        controller.setBookStatus("pending"); 
        Scene pendingBookScene = new Scene(root);
        SetStageData(PendungMainStage, pendingBookScene, "img1.jpg", "Books Pending", 600, 250);
        PendungMainStage.show();
        /*
        Parent root = FXMLLoader.load(getClass().getResource("/View/LibririanSubscribeDashorad.fxml"));
        Scene pendingBookScene = new Scene(root);
        SetStageData(PendungMainStage, pendingBookScene, "img1.jpg", " BorrowBook Statics", 600, 250);
        AdminStage.close();
        PendungMainStage.show();
         */
    }

    @FXML
    private void showBooksAprovedStage(MouseEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/View/LibririanSubscribeDashorad.fxml"));
        Parent root = loader.load();
        LibriruanSubscribeDashoradController controller = loader.getController();
        controller.setBookStatus("Approved"); 
        Scene approvedBookScene = new Scene(root);
        SetStageData(AprovedMainStage, approvedBookScene, "img1.jpg", "Books Approved", 600, 250);
        AprovedMainStage.show();

        /*
        Parent root = FXMLLoader.load(getClass().getResource("/View/LibririanSubscribeDashorad.fxml"));
        Scene AproveBookScene = new Scene(root);
        SetStageData(AprovedMainStage, AproveBookScene, "img1.jpg", " BorrowBook Statics", 600, 250);
        AdminStage.close();
        AprovedMainStage.show();
         */
    }

    //-----------------------------------------
    private void filterBooksByStatus(String status) {
        ObservableList<BorrowBookDetaiels> filter = FXCollections.observableArrayList();
        for (BorrowBookDetaiels item : borrowBookDetaiels) {
            if ("All".equals(status) || item.getStatus().equalsIgnoreCase(status)) {
                filter.add(item);
            }
        }
        TableViewBorrow.setItems(filter);
    }

    //---------------------------------------------------------------
    public void calculateLibririnCounts() {
        int pendingBooksCount = 0;
        int approvedBooksCount = 0;
        int allBook = 0;

        for (BorrowBookDetaiels bbd : borrowBookDetaiels) {
            String status = bbd.getStatus();
            if (status.equals("pending")) {
                pendingBooksCount++;
            } else if (status.equals("Approved")) {
                approvedBooksCount++;
            }
        }
        borrowedNumber.setText(pendingBooksCount + approvedBooksCount + "");
        pendingNumber.setText(pendingBooksCount + "");
        aprovedNumber.setText(approvedBooksCount + "");

        for (Book b : books) {
            allBook++;
        }
        booksNumber.setText(allBook + "");
    }

    private void rejectBorrowRequest(BorrowBookDetaiels bbd) {
        borrowBookDetaiels.remove(bbd);
        TableViewBorrow.getItems().remove(bbd);
        BorrowBookDetaielsHandler.DeleteBookDetaiels(bbd);
        TableViewBorrow.refresh();
    }

}

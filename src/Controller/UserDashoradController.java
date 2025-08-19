/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Database.BorrowBookDetaielsHandler;
import Database.UserDatabaseHandler;
import Model.Book;
import Model.BorrowBook;
import Model.BorrowBookDetaiels;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.AdminStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.Categories;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.LibriranStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.SetStageData;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.UserProfileStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.UserStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.Userlogin;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.books;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.borrowBookDetaiels;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.borrowBooks;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.loginStage;

/**
 * FXML Controller class
 *
 * @author hp
 */
public class UserDashoradController implements Initializable {

    @FXML
    private Label SidebareHome;
    @FXML
    private Label SidebareBorrowBookMangments;
    @FXML
    private Label SidebareBorrowedBookMangments;
    @FXML
    private AnchorPane anchorePaneHome;
    @FXML
    private AnchorPane anchorePaneBorrowBookMangments;
    @FXML
    private AnchorPane anchorePaneBorrowedBookMangments;

    @FXML
    private ImageView UserProfileImage;
    @FXML
    private Label UserProfileFullname;
    @FXML
    private ComboBox<String> BorrowBookCategoryFilter;
    @FXML
    private ComboBox<String> BorrowBookSelectBookFilter;
    @FXML
    private ImageView BorrowBookImage;
    @FXML
    private TextField publishDateTfBorrow;
    @FXML
    private Button btn_Borrow;
    @FXML
    private TextField publisherTfBorrow;
    @FXML
    private TextField categoryTfBorrow;
    @FXML
    private TextField copyCountTfBorrow;
    @FXML
    private TextField pageCountTFBorrow;
    @FXML
    private TextField titleTfBorrow;
    @FXML
    private TextField authorTfBorrow;
    @FXML
    private TextField isbnTfBorrow;

    public static int book_id = -1;
    @FXML
    private Label SidebareLogout;

    public String BookimageName = null;
    Image[] BookImage = {null};
    @FXML
    private HBox aaaa;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        SidebareHome.getStyleClass().add("sidebare-label");
        SidebareBorrowBookMangments.getStyleClass().add("sidebare-label");
        SidebareBorrowedBookMangments.getStyleClass().add("sidebare-label");
        SidebareLogout.getStyleClass().add("sidebare-label");
        setSelectedSidebar(SidebareHome, anchorePaneHome);

        //set user data
//        UserProfileImage.setImage(new Image(Userlogin.getProfileImagePath()));
//        UserProfileFullname.setText(Userlogin.getFullName());
        UserProfileImage.imageProperty().bind(
                Bindings.createObjectBinding(
                        () -> new Image(Userlogin.getProfileImagePath()), Userlogin.ProfileImagePathProperty()
                ));
        UserProfileFullname.textProperty().bind(Userlogin.FullNameProparty());

        //------------------------Borrow Book 
        // BorrowBookSelectBookFilter.getItems().addAll("Java","Php","Laravel");
        BorrowBookCategoryFilter.getItems().addAll(Categories);

        setBorrowBtnStatus(btn_Borrow, "btn_Borrow_Borrow", "Borrow", false);
        showBorrowedBooks();

    }

    @FXML
    private void ShowSidebareHome(MouseEvent event) {
        setSelectedSidebar(SidebareHome, anchorePaneHome);
    }

    @FXML
    private void ShowSidebareBorrowBooMangments(MouseEvent event) {
        setSelectedSidebar(SidebareBorrowBookMangments, anchorePaneBorrowBookMangments);
    }

    @FXML
    private void ShowSidebareBorrowedBookMangments(MouseEvent event) {
        setSelectedSidebar(SidebareBorrowedBookMangments, anchorePaneBorrowedBookMangments);
    }

    @FXML
    private void ShowSidebareLogout(MouseEvent event) {
        UserStage.close();
        loginStage.show();
    }

    public void setSelectedSidebar(Label selectedLabel, AnchorPane selectedAnchorPane) {
        SidebareHome.getStyleClass().remove("selected");
        SidebareBorrowBookMangments.getStyleClass().remove("selected");
        SidebareBorrowedBookMangments.getStyleClass().remove("selected");
        selectedLabel.getStyleClass().add("selected");

        //----------------------------
        anchorePaneHome.setVisible(false);
        anchorePaneBorrowBookMangments.setVisible(false);
        anchorePaneBorrowedBookMangments.setVisible(false);
        selectedAnchorPane.setVisible(true);
    }

    @FXML
    private void Logout(MouseEvent event) {
        UserStage.close();
        loginStage.show();
    }

    @FXML
    private void ShowUserProfileStage(MouseEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("/View/UserProfile.fxml"));
        Scene UserProfileScene = new Scene(root);
        SetStageData(UserProfileStage, UserProfileScene, "img1.jpg", "UserProfile", 600, 250);
        UserStage.close();
        UserProfileStage.show();
    }

    @FXML
    private void Search(ActionEvent event) {

        boolean Haserror = false;
        if (!validateCombobox(BorrowBookCategoryFilter)) {
            Haserror = true;
            System.out.println("Error validateCombobox");
        }

        if (!validateCombobox(BorrowBookSelectBookFilter)) {
            Haserror = true;
            System.out.println("Error validateCombobox");
        }
        if (!Haserror) {

            String BookName = BorrowBookSelectBookFilter.getValue();
            String BookData[] = BookName.split("-");
            int bookId = Integer.parseInt(BookData[0]);
            Book selectBook = getSelectedBook(bookId);
            if (selectBook != null) {
                book_id = bookId;
                titleTfBorrow.setText(selectBook.getTitle());
                authorTfBorrow.setText(selectBook.getAuthor());
                pageCountTFBorrow.setText(selectBook.getPageCount() + "");
                copyCountTfBorrow.setText(selectBook.getCopyCount() + "");
                publisherTfBorrow.setText(selectBook.getPublisher());
                publishDateTfBorrow.setText(selectBook.getPublidhDate());
                categoryTfBorrow.setText(selectBook.getCatgeory());
                isbnTfBorrow.setText(selectBook.getIsban());
                BorrowBookImage.setImage(new Image(selectBook.getBookImagePath()));
                String Status = CheckBorrowBooksStatus(Userlogin.getId(), bookId);

                if (Status == null) {
                    setBorrowBtnStatus(btn_Borrow, "btn_Borrow_Borrow", "Borrow", false);
                }
                if (Status.equals("pending")) {

                    setBorrowBtnStatus(btn_Borrow, "btn_Borrow_pending", "pending", true);
                }
                if (Status.equals("Approved")) {
                    setBorrowBtnStatus(btn_Borrow, "btn_Borrow_approved", "Approved", true);

                }
            }

        }

    }

    public void setBorrowBtnStatus(Button btn, String cssClass, String Status, boolean btnDisable) {
        btn.setText(Status);
        btn.getStyleClass().removeAll("btn_Borrow_Borrow", "btn_Borrow_pending", "btn_Borrow_approved");
        btn.getStyleClass().add(cssClass);
        btn.setDisable(btnDisable);
    }

    public String CheckBorrowBooksStatus(int userid, int bookid) {
        String Status = null;
        for (BorrowBookDetaiels bdd : borrowBookDetaiels) {
            if (bdd.getUserId() == userid && bdd.getBookId() == bookid) {
                Status = bdd.getStatus();
            }
        }
        return Status;
    }

    public boolean validateCombobox(ComboBox<String> cb) {
        boolean validate = false;
        if (cb.getValue() == null) {
            cb.getStyleClass().removeAll("valid", "invalid");
            cb.getStyleClass().add("invalid");
        } else {
            cb.getStyleClass().removeAll("valid", "invalid");
            cb.getStyleClass().add("valid");
            validate = true;
        }
        return validate;
    }

    public Book getSelectedBook(int bid) {
        Book book = null;
        for (Book b : books) {
            if (b.getId() == bid) {
                book = b;
            }
        }
        return book;
    }

    @FXML
    private void UploadFormsBookImage(MouseEvent event) {
    }

    @FXML
    private void BorrowBook(ActionEvent event) {
        if (book_id > 0) {
            Book b = getBookDetaiels(book_id);
            if (b != null) {
                BorrowBook bb = new BorrowBook(Userlogin.getId(), book_id);
                borrowBooks.add(bb);
                BorrowBookDetaiels bbd = new BorrowBookDetaiels(Userlogin.getId(), Userlogin.getUserName(), Userlogin.getProfileImagePath(), b.getId(), b.getTitle(), b.getBookImagePath(), "pending");
                borrowBookDetaiels.add(bbd);
                BorrowBookDetaielsHandler.AddBookDetaiels(bbd);
                Alert alert = new Alert(Alert.AlertType.INFORMATION, " your is Requst is pending ");
                alert.showAndWait();
                ClearBorrowBook(event);
            }
        } else {

            Alert alert = new Alert(Alert.AlertType.ERROR, "please make sareach ");
            alert.showAndWait();
        }

    }

    public Book getBookDetaiels(int bid) {
        Book sb = null;
        for (Book b : books) {
            if (b.getId() == bid) {
                sb = b;
            }
        }
        return sb;
    }

    @FXML
    private void ClearBorrowBook(ActionEvent event) {

        titleTfBorrow.setText("");
        authorTfBorrow.setText("");
        pageCountTFBorrow.setText("");
        copyCountTfBorrow.setText("");
        publisherTfBorrow.setText("");
        publishDateTfBorrow.setText("");
        categoryTfBorrow.setText("");
        isbnTfBorrow.setText("");
        BorrowBookImage.setImage(new Image("/images/WhatsApp Image 2024-09-19 at 3.28.25 PM.jpeg"));
        BorrowBookCategoryFilter.setValue(null);
        BorrowBookSelectBookFilter.setValue(null);
        BorrowBookCategoryFilter.getStyleClass().removeAll("valid", "invalid");
        BorrowBookSelectBookFilter.getStyleClass().removeAll("valid", "invalid");

        setBorrowBtnStatus(btn_Borrow, "btn_Borrow_Borrow", "Borrow", false);
        book_id = -1;

    }

    @FXML
    private void FilterBookOfCategory(ActionEvent event) {
        String SelectCategory = BorrowBookCategoryFilter.getValue();
        BorrowBookSelectBookFilter.getItems().clear();
        for (Book b : books) {
            if (b.getCatgeory().equals(SelectCategory)) {
                BorrowBookSelectBookFilter.getItems().add(b.getId() + "-" + b.getTitle());
            }
        }

    }

    //-------------------------------------------------------------------------------
    public void showBorrowedBooks() {
        borrowBookDetaiels = BorrowBookDetaielsHandler.getBookDetaielsData();
        aaaa.getChildren().clear();
        for (BorrowBookDetaiels bookDetails : borrowBookDetaiels) {

            if (Userlogin.getId() == bookDetails.getUserId()) {
                VBox vBox = new VBox();
                vBox.setSpacing(10);

                ImageView imageView = new ImageView(new Image(bookDetails.getBookImage()));
                imageView.setFitWidth(100);
                imageView.setFitHeight(100);

                Label titleLab = new Label(bookDetails.getBookTitle());

                Label statusLab = new Label("Status: " + bookDetails.getStatus());

                Label DateLab = new Label();
                if ("pending".equalsIgnoreCase(bookDetails.getStatus())) {
                    bookDetails.setReturnDate(null);
                    DateLab.setText("Deliver Date: null");
                } else if ("Approved".equalsIgnoreCase(bookDetails.getStatus())) {
                    bookDetails.setReturnDateToCurrentDateIfNull();
                    DateLab.setText("Deliver Date: " + bookDetails.getReturnDate().toString());
                }

                Button actionButton = new Button();
                if ("pending".equalsIgnoreCase(bookDetails.getStatus())) {
                    actionButton.setText("pending");
                    actionButton.setDisable(true);
                } else if ("Approved".equalsIgnoreCase(bookDetails.getStatus())) {
                    actionButton.setText("Return");
                    actionButton.setOnAction(e -> cancelBook(bookDetails));
                   aaaa.getChildren().remove(vBox);
                }

                vBox.setSpacing(10);
                vBox.getChildren().addAll(imageView, titleLab, DateLab, statusLab, actionButton);
                vBox.setAlignment(Pos.CENTER);
                vBox.getStyleClass().add("VboxStyle");
                aaaa.getChildren().add(vBox);
                aaaa.setSpacing(20);
            }
        }
    }

    public void cancelBook(BorrowBookDetaiels bookDetails) {
         bookDetails.setStatus("Borrowed");
    bookDetails.setReturnDate(null);
        borrowBookDetaiels.remove(bookDetails);
        BorrowBookDetaielsHandler.UpdateBookDetaiels(bookDetails);
        showBorrowedBooks();

        aaaa.getChildren().removeIf(item -> {
            if (item instanceof VBox) {
                VBox vBox = (VBox) item;
                Label titleLabel = (Label) vBox.getChildren().get(1);
                return titleLabel.getText().equals(bookDetails.getBookTitle());
            }
            return false;
        });

        /*
    BorrowBookDetaielsHandler.UpdateBookDetaiels(bookDetails);
    borrowBookDetaiels.remove(bookDetails);
    displayBorrowedBooks();
         */
    }

}

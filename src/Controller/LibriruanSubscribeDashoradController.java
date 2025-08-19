package Controller;

import Model.BorrowBookDetaiels;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.AprovedMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.BooksSubscribersMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.BorrowedMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.LibriranStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.PendungMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.borrowBookDetaiels;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.loginStage;

public class LibriruanSubscribeDashoradController implements Initializable {

    @FXML
    private TextField scbribeSeacherBook;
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
    private TableView<BorrowBookDetaiels> TableViewBooks;

    private String bookStatus = "All";

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        UserIDColumn.setCellValueFactory(new PropertyValueFactory<>("userId"));
        UserNameColumn.setCellValueFactory(new PropertyValueFactory<>("userName"));
        BookIdColumn.setCellValueFactory(new PropertyValueFactory<>("BookId"));
        BookTitleColumn.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        StatusBorrowColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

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

        if (borrowBookDetaiels != null && !borrowBookDetaiels.isEmpty()) {
            System.out.println("Total books: " + borrowBookDetaiels.size());
        } else {
            System.out.println("No books available.");
        }

        filterBooksByStatus(bookStatus);

        scbribeSeacherBook.textProperty().addListener((observable, oldValue, newValue) -> {
            filterBooksByStatus(bookStatus, newValue);
        });
    }

    public void setBookStatus(String status) {
        this.bookStatus = status;
        filterBooksByStatus(status);
    }

    private void filterBooksByStatus(String status, String searchKeyword) {
        ObservableList<BorrowBookDetaiels> filteredList = FXCollections.observableArrayList();
        for (BorrowBookDetaiels item : borrowBookDetaiels) {
            boolean matchesStatus = status.equals("All") || item.getStatus().equalsIgnoreCase(status);
            boolean matchesSearch = item.getUserName().toLowerCase().contains(searchKeyword.toLowerCase())
                    || item.getBookTitle().toLowerCase().contains(searchKeyword.toLowerCase());
            if (matchesStatus && matchesSearch) {
                filteredList.add(item);
            }
        }
        System.out.println("Filtered books count: " + filteredList.size());
        TableViewBooks.setItems(filteredList);
    }

    private void filterBooksByStatus(String status) {
        ObservableList<BorrowBookDetaiels> filteredList = FXCollections.observableArrayList();
        for (BorrowBookDetaiels item : borrowBookDetaiels) {
            if (status.equals("All") || item.getStatus().equalsIgnoreCase(status)) {
                filteredList.add(item);
            }
        }
        System.out.println("Filtered books count: " + filteredList.size());
        TableViewBooks.setItems(filteredList);
    }

    @FXML
    private void sherach(ActionEvent event) {
        String searchKeyword = scbribeSeacherBook.getText().toLowerCase();
        filterBooksByStatus(bookStatus, searchKeyword);
    }

    @FXML
    private void ClearBook(ActionEvent event) {
        scbribeSeacherBook.clear();
        filterBooksByStatus(bookStatus);
    }

    @FXML
    private void Logout(MouseEvent event) {
        BooksSubscribersMainStage.close();
        PendungMainStage.close();
        AprovedMainStage.close();
        LibriranStage.show();

    }

    @FXML
    private void SetSelectedBookToForm(MouseEvent event) {
    }

}

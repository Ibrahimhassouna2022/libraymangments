/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Model.User;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.AdminStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.AdminsMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.LibriranMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.SubscribersMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.UserMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.Users;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.books;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.loginStage;

public class SubscribeDashoradController implements Initializable {

    @FXML
    private TableColumn<User, ImageView> UserimageColumn;

    @FXML
    private TableColumn<User, String> emailColumn;

    @FXML
    private TableColumn<User, String> fullNameColumn;

    @FXML
    private TableColumn<User, String> passwordColumn;

    @FXML
    private TableColumn<User, String> phoneColumn;

    @FXML
    private TableColumn<User, String> roleColumn;

    @FXML
    private TextField scbribeSeacher;

    @FXML
    private TableView<User> tableVeiwUser;

    @FXML
    private TableColumn<User, ImageView> userNameColumn;

    Image[] profileImage = {null};
    private String roleFilter;

    @Override

    public void initialize(URL url, ResourceBundle rb) {

        fullNameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        userNameColumn.setCellValueFactory(new PropertyValueFactory<>("userName"));
        passwordColumn.setCellValueFactory(new PropertyValueFactory<>("password"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));

        UserimageColumn.setCellValueFactory(cellData -> {
            ImageView userImage = new ImageView(cellData.getValue().getProfileImagePath());
            userImage.setFitWidth(40);
            userImage.setFitHeight(40);

            userImage.setOnMouseClicked(event -> {
                User selectedUser = cellData.getValue();
                String roleFilter = selectedUser.getRole();
                ObservableList<User> filteredUsers = FXCollections.observableArrayList();
                for (User user : Users) {
                    if (user.getRole().equals(roleFilter)) {
                        filteredUsers.add(user);
                    }
                }

                tableVeiwUser.setItems(filteredUsers);
            });

            return new SimpleObjectProperty<>(userImage);
        });

        tableVeiwUser.setItems(Users);

        scbribeSeacher.textProperty().addListener((observable, oldValue, newValue) -> {
            String searchText = newValue.toLowerCase();
            ObservableList<User> filteredUsers = FXCollections.observableArrayList();
            for (User user : Users) {
                if (user.getFullName().toLowerCase().contains(searchText)
                        || user.getUserName().toLowerCase().contains(searchText)
                        || user.getEmail().toLowerCase().contains(searchText)
                        || user.getPhone().toLowerCase().contains(searchText)
                        || user.getRole().toLowerCase().contains(searchText)) {
                    filteredUsers.add(user);
                }
            }
            tableVeiwUser.setItems(filteredUsers);
        });
    }

    @FXML
    void ClearUser(ActionEvent event) {
        scbribeSeacher.clear();

    }

    @FXML
    void Logout(MouseEvent event) {
        SubscribersMainStage.close();
        LibriranMainStage.close();
        UserMainStage.close();
        AdminStage.show();
    }

    @FXML
    private void sherach(ActionEvent event) {
        String searchText = scbribeSeacher.getText().toLowerCase();
        ObservableList<User> filteredUsers = FXCollections.observableArrayList();
        for (User user : Users) {
            if (user.getFullName().toLowerCase().contains(searchText)
                    || user.getUserName().toLowerCase().contains(searchText)
                    || user.getEmail().toLowerCase().contains(searchText)
                    || user.getPhone().toLowerCase().contains(searchText)
                    || user.getRole().toLowerCase().contains(searchText)) {

                filteredUsers.add(user);
            }
        }
        if (filteredUsers.isEmpty()) {

            tableVeiwUser.setItems(FXCollections.observableArrayList());
        } else {
            tableVeiwUser.setItems(filteredUsers);
        }
    }

    public void setRoleFilter(String roleFilter) {
        this.roleFilter = roleFilter;
        applyRoleFilter();
    }

    private void applyRoleFilter() {
        if (roleFilter != null && !roleFilter.isEmpty()) {
            ObservableList<User> filteredUsers = FXCollections.observableArrayList();
            if (roleFilter.equals("AllSubscriber")) {
                tableVeiwUser.setItems(Users);
            } else {
                for (User user : Users) {
                    if (user.getRole().equals(roleFilter)) {
                        filteredUsers.add(user);
                    }
                }
                tableVeiwUser.setItems(filteredUsers);
            }
        }

    }

}

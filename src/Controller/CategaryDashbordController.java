/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.AdminStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.CategaryMangmentStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.Categories;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.loginStage;

/**
 * FXML Controller class
 *
 * @author hp
 */
public class CategaryDashbordController implements Initializable {

    @FXML
    private Label CategaryLabelError;

    @FXML
    private TextField CategaryTf;

    private AdminDashoradController admainDashboardController;

    public void setDashboardController(AdminDashoradController controller) {
        this.admainDashboardController = controller;
    }

    @FXML
    void addCategarys(ActionEvent event) {
        if (admainDashboardController != null) {
            admainDashboardController.updateCategoryComboBoxes(Categories);
        } else {
            System.out.println("Category already exists!");
        }

        if (Categories.contains(CategaryTf.getText())) {
            CategaryLabelError.setText("Category already exists!");
        } else if (CategaryTf.getText().isEmpty()) {

            CategaryLabelError.setText("catgery is required");

        } else {

            Categories.addAll(CategaryTf.getText());
            admainDashboardController.updateCategoryComboBoxes(Categories);

            Alert alert = new Alert(Alert.AlertType.INFORMATION, " catrgery is add ");
            alert.showAndWait();
        }
       
      
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    @FXML
    private void cancelBookMangments(ActionEvent event) {
        CategaryMangmentStage.close();
        AdminStage.show();
    }
}

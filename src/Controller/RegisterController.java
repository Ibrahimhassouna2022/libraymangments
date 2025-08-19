/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Model.User;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.embed.swing.SwingFXUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import javax.imageio.ImageIO;
import scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.RegisterStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.Users;

/**
 * FXML Controller class
 *
 * @author hp
 */
public class RegisterController implements Initializable {

    @FXML
    private ImageView UserProfileImage;
    @FXML
    private Label profilePicterLabelError;
    @FXML
    private TextField fullNameTf;
    @FXML
    private Label fullNameLabelError;
    @FXML
    private ComboBox<String> roleComboBox;
    @FXML
    private Label roleLabelError;
    @FXML
    private TextField usernameTf;
    @FXML
    private Label usernameLabelError;
    @FXML
    private PasswordField passwordTf;
    @FXML
    private Label passwordLabelError;
    @FXML
    private TextField emailTf;
    @FXML
    private Label emailLabelError;
    @FXML
    private TextField phoneTf;
    @FXML
    private Label phoneLabelError;

    private String imageName;

    @FXML
    void ShowLoginPage(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/View/Login.fxml"));
        Scene loginScene = new Scene(root);
        Scenbuilderlibraymangmentsystem.SetStageData(Scenbuilderlibraymangmentsystem.loginStage, loginScene, "img1.jpg", "Login", 600, 250);
        Scenbuilderlibraymangmentsystem.loginStage.show();
        Scenbuilderlibraymangmentsystem.RegisterStage.hide();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        roleComboBox.getItems().addAll("User", "Libriran", "Admin");
        roleComboBox.setValue("User");
        roleComboBox.setDisable(true);
    }

    @FXML
    private void UploadUserImageProfile(MouseEvent event) {

        Image[] profileImage = {null};
        UserProfileImage.setOnMouseClicked(e -> {
            FileChooser fileChooser = new FileChooser();
            File file = fileChooser.showOpenDialog(RegisterStage);
            if (file != null) {
                profileImage[0] = new Image(file.toURI().toString());
                UserProfileImage.setImage(profileImage[0]);
                this.imageName = "/images/" + file.getName();
                try {
                    saveimage(profileImage[0], file.getName());
                } catch (IOException ex) {
                    Logger.getLogger(Scenbuilderlibraymangmentsystem.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }

    @FXML
    private void Register(ActionEvent event) {
        fullNameLabelError.setText("");
        usernameLabelError.setText("");
        passwordLabelError.setText("");
        emailLabelError.setText("");
        phoneLabelError.setText("");
        profilePicterLabelError.setText("");
        roleLabelError.setText("");

        boolean hasError = false; // از كانالمستخدم مدخل كل البيانات
        if (fullNameTf.getText().isEmpty()) {
            fullNameLabelError.setText("fullName is required");
            hasError = true;
        }
        if (usernameTf.getText().isEmpty()) {
            usernameLabelError.setText("UserName is required");
            hasError = true;
        }
        if (passwordTf.getText().isEmpty()) {
            passwordLabelError.setText(" Password is required");
            hasError = true;
        }
        if (emailTf.getText().isEmpty()) {
            emailLabelError.setText("Email is required");
            hasError = true;
        }
        if (phoneTf.getText().isEmpty()) {
            phoneLabelError.setText(" Phone is required");
            hasError = true;
        }
        if (this.imageName == null) {
            profilePicterLabelError.setText(" Image is required");
            hasError = true;
        }
        if (!hasError) { // لا يوجد خطا
            boolean isFoundUser = UserExiest(usernameTf.getText(), passwordTf.getText());
            if (!isFoundUser) {
                User newUser = new User(fullNameTf.getText(), usernameTf.getText(), passwordTf.getText(), emailTf.getText(), phoneTf.getText(), roleComboBox.getValue(), this.imageName.toString());
                Users.add(newUser);
                // ----------------------alert
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "User has Been Registerd");
                alert.showAndWait();

                //-------clear input
                fullNameTf.clear();
                usernameTf.clear();
                passwordTf.clear();
                emailTf.clear();
                phoneTf.clear();
                this.imageName = null;
                Scenbuilderlibraymangmentsystem.loginStage.show();
                Scenbuilderlibraymangmentsystem.RegisterStage.hide();

            } else {
                usernameLabelError.setText("User already exists with this username and password");
            }
        }

    }
//----------------------------------hrlper

    public boolean UserExiest(String username, String password) {
        boolean userfound = false;
        for (User user : Users) {
            if (user.getUserName().equals(username) && user.getPassword().equals(password)) {
                userfound = true;
            }
        }
        return userfound;
    }

    public void saveimage(Image img, String name) throws IOException {
        String projectPath = System.getProperty("user.dir");
        String imagesFolderPath = projectPath + "/src/images";

        File imagesFolder = new File(imagesFolderPath);
        if (!imagesFolder.exists()) {
            imagesFolder.mkdir();
        }
        String fullFilePath = imagesFolderPath + "/" + name;
        File file = new File(fullFilePath);
        BufferedImage BI = SwingFXUtils.fromFXImage(img, null);

        ImageIO.write(BI, "jpg", file);
    }
}

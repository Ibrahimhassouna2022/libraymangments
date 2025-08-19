/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Model.User;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.AdminStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.LibriranStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.SetStageData;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.UserStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.loginStage;

/**
 * FXML Controller class
 *
 * @author hp
 */
public class LoginController implements Initializable {

    @FXML
    private ImageView LoginImageView;

    @FXML
    private Label PasswordLabelError;

    @FXML
    private TextField PasswordTf;

    @FXML
    private Label UserNameLabelError;

    @FXML
    private TextField UserNameTf;

    @FXML
    void LoginUser(ActionEvent event) throws IOException {

        UserNameLabelError.setText("");
        PasswordLabelError.setText("");

        String username = UserNameTf.getText();
        String password = PasswordTf.getText();
        User user = validdateUser(username, password);

        if (user == null) {
            if (username.isEmpty()) {
                UserNameLabelError.setText("UserName is Required");
            } else if (password.isEmpty()) {
                PasswordLabelError.setText(" Password is Required");
            } else {
                UserNameLabelError.setText("Invalid UserName or Required");
            }
        } else {
            Scenbuilderlibraymangmentsystem.Userlogin = user;
            if (user.getRole().equals("Admin")) {
                System.out.println(" Welcome Admin Correct User.....");

                Parent AdminStageroot = FXMLLoader.load(getClass().getResource("/View/AdminDashorad.fxml"));
                Scene AdminScene = new Scene(AdminStageroot);
                SetStageData(AdminStage, AdminScene, "img1.jpg", "AdminDashord", 50, 50);

                loginStage.hide();
                AdminStage.show();
               } else if (user.getRole().equals("Librinin")) {
                System.out.println(" Welcome Librinin Correct User.....");

                Parent LibriranStageroot = FXMLLoader.load(getClass().getResource("/View/LibriranDashorad.fxml"));
                Scene LibriranScene = new Scene(LibriranStageroot);
                SetStageData(LibriranStage, LibriranScene, "img1.jpg", "LibriranDashord", 50, 50);
               
                loginStage.hide();
                LibriranStage.show();
            } else {
                System.out.println(" Welcome User Correct User.....");
               Parent UserStageroot = FXMLLoader.load(getClass().getResource("/View/UserDashorad.fxml"));
              //UserDashoradController controller = new UserDashoradController(librarianController);
                Scene UserScene = new Scene(UserStageroot);
               SetStageData(UserStage, UserScene, "img1.jpg", "UserDashord", 50, 50);
                loginStage.show();
                UserStage.show();
            }
        }

    }

    @FXML
    void ShowRegisterPage(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/View/Register.fxml"));
        Scene registerScene = new Scene(root);
        Scenbuilderlibraymangmentsystem.SetStageData(Scenbuilderlibraymangmentsystem.RegisterStage, registerScene, "img1.jpg", "Register", 600, 250);
        Scenbuilderlibraymangmentsystem.RegisterStage.show();
        Scenbuilderlibraymangmentsystem.loginStage.hide();

    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
//        System.out.println("initialize...");
//        Scenbuilderlibraymangmentsystem.Users.add(new User(1,"Firs Foad Aliila", "admin", "admin123", "f@gmail.com", "0594974451", "Admin", "/images/IMG-20240821-WA0007.jpg"));
//        Scenbuilderlibraymangmentsystem.Users.add(new User(2,"Ahmed Foad Aliila", "lib", "lib123", "a@gmail.com", "0594974451", "Librinin", "/images/IMG-20220806-WA0009.jpg"));
//        Scenbuilderlibraymangmentsystem.Users.add(new User(3,"shady Foad Aliila", "user", "user123", "s@gmail.com", "0594974451", "User", "/images/IMG-20220806-WA0010.jpg"));

    }

    //-------------------------------helper Function------------------
    public User validdateUser(String username, String Password) {
        for (User user : Scenbuilderlibraymangmentsystem.Users) {
            if (user.getUserName().equals(username) && user.getPassword().equals(Password)) {
                return user;
            }
        }
        return null;
    }

}

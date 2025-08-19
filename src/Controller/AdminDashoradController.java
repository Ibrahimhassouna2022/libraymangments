/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Database.BookDatabaseHandler;
import Database.UserDatabaseHandler;
import Model.Book;
import Model.User;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javax.imageio.ImageIO;
import scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.AdminStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.AdminsMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.CategaryMangmentStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.Categories;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.LibriranMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.LibriranStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.SetStageData;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.SubscribersMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.UserMainStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.UserProfileStage;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.Userlogin;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.Users;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.books;
import static scenbuilderlibraymangmentsystem.Scenbuilderlibraymangmentsystem.loginStage;

/**
 * FXML Controller class
 *
 * @author hp
 */
public class AdminDashoradController implements Initializable {

    @FXML
    private Label SidebareBookMangments;

    @FXML
    private Label SidebareHome;

    @FXML
    private Label SidebareUserMangments;

    @FXML
    private Label UserProfileFullname;

    @FXML
    private ImageView UserProfileImage;

    @FXML
    private AnchorPane anchorePaneBookMangments;

    @FXML
    private AnchorPane anchorePaneHome;

    @FXML
    private AnchorPane anchorePaneUserMangments;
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
    @FXML
    private TableView<User> tableVeiwUser;
    @FXML
    private TableColumn<User, String> fullNameColumn;
    @FXML
    private TableColumn<User, String> roleColumn;
    @FXML
    private TableColumn<User, String> userNameColumn;
    @FXML
    private TableColumn<User, String> passwordColumn;
    @FXML
    private TableColumn<User, String> emailColumn;
    @FXML
    private TableColumn<User, String> phoneColumn;
    @FXML
    private TableColumn<User, ImageView> UserimageColumn;

    public String imageName = null;
    public String BookimageName = null;
    @FXML
    private ComboBox<String> UserRoleFilter;
    Image[] profileImage = {null};
    Image[] BookImage = {null};
    @FXML
    private ImageView FormsBookImage;
    @FXML
    private Label FormsBookImageLabelError;
    @FXML
    private ComboBox<String> FormCategroyComboBox;
    @FXML
    private Label FormCategroyComboBoxLabelError;
    @FXML
    private ComboBox<String> LahguagesComboBox;
    @FXML
    private Label LahguagesComboBoxLabelError;
    @FXML
    private TextField titleTf;
    @FXML
    private Label titleLabelError;
    @FXML
    private TextField authorTf;
    @FXML
    private Label authorLabelError;
    @FXML
    private TextField isbnTf;
    @FXML
    private Label isbnLabelError;
    @FXML
    private TextField publishDateTf;
    @FXML
    private Label publishDateLabelError;
    @FXML
    private TextField pageCountTF;
    @FXML
    private Label pageCountLabelError;
    @FXML
    private TextField copyCountTf;
    @FXML
    private Label copyCountLabelError;
    @FXML
    private TextField publisherTf;
    @FXML
    private Label publishertLabelError;
    @FXML
    private ComboBox<String> BookFilter;
    @FXML
    private TableView<Book> tableVeiwBook;
    @FXML
    private TableColumn<Book, String> titleColumn;
    @FXML
    private TableColumn<Book, String> authorColumn;
    @FXML
    private TableColumn<Book, String> catgeoryColumn;
    @FXML
    private TableColumn<Book, String> isbnColumn;
    @FXML
    private TableColumn<Book, Integer> copyCountColumn;
    @FXML
    private TableColumn<Book, ImageView> BookimageViewColumn;
    @FXML
    private TableColumn<Book, String> LanguageColumn;
    //  private TableColumn<Book, Integer> pageCountViewColumn;
    @FXML
    private TableColumn<Book, Integer> pageCountColumn;
    @FXML
    private Label userNumber;
    @FXML
    private ImageView showUsers;
    @FXML
    private ImageView showLibrarian;
    @FXML
    private Label librarianNumber;
    @FXML
    private Label adminNumber;
    @FXML
    private ImageView showAdmins;
    @FXML
    private ImageView showSubscribers;
    @FXML
    private Label subscribersNumber;
    @FXML
    private Label SidebareLougout;
    @FXML
    private Label FormsBookImageLabelError1;
    @FXML
    private Label FormsBookImageLabelError111;
    @FXML
    private Label FormsBookImageLabelError11;
    @FXML
    private Label SidebareStatistic;
    @FXML
    private AnchorPane anchorePaneStatistic;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        calculateSubsriberCounts();
        SidebareHome.getStyleClass().add("sidebare-label");
        SidebareUserMangments.getStyleClass().add("sidebare-label");
        SidebareBookMangments.getStyleClass().add("sidebare-label");
        setSelectedSidebar(SidebareHome, anchorePaneHome);

        //set userlogin data
//        UserProfileImage.setImage(new Image(Userlogin.getProfileImagePath()));
//        UserProfileFullname.setText(Userlogin.getFullName());
        UserProfileImage.imageProperty().bind(
                Bindings.createObjectBinding(
                        () -> new Image(Userlogin.getProfileImagePath()), Userlogin.ProfileImagePathProperty()
                ));
        UserProfileFullname.textProperty().bind(Userlogin.FullNameProparty());
        //------------------------- set Role Data
        roleComboBox.getItems().addAll("User", "Librinin", "Admin");
        roleComboBox.setValue("User");
        UserRoleFilter.getItems().addAll("All", "User", "Librinin ", "Admin");

        //set cell Date for UserTable
        fullNameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        userNameColumn.setCellValueFactory(new PropertyValueFactory<>("userName"));
        passwordColumn.setCellValueFactory(new PropertyValueFactory<>("password"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        UserimageColumn.setCellValueFactory(cellData -> {
            ImageView userImag = new ImageView(cellData.getValue().getProfileImagePath());
            userImag.setFitWidth(40);
            userImag.setFitHeight(40);
            return new SimpleObjectProperty<>(userImag);
        });

        tableVeiwBook.setItems(books);

        //-----set Book Combobox 
        LahguagesComboBox.getItems().addAll("AR", "EN");

        FormCategroyComboBox.getItems().addAll(Categories);
        BookFilter.getItems().add("All");
        BookFilter.getItems().addAll(Scenbuilderlibraymangmentsystem.Categories);

        //    ---------- Set Formater------------
        copyCountTf.setTextFormatter(new TextFormatter<>(change
                -> change.getControlNewText().matches("^[0-9]*$") ? change : null));

        pageCountTF.setTextFormatter(new TextFormatter<>(change
                -> change.getControlNewText().matches("^[0-9]*$") ? change : null));

        //set cell Date for BookTable
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("Author"));
        catgeoryColumn.setCellValueFactory(new PropertyValueFactory<>("Catgeory"));
        isbnColumn.setCellValueFactory(new PropertyValueFactory<>("Isban"));
        pageCountColumn.setCellValueFactory(new PropertyValueFactory<>("PageCount"));
        copyCountColumn.setCellValueFactory(new PropertyValueFactory<>("CopyCount"));
        LanguageColumn.setCellValueFactory(new PropertyValueFactory<>("language"));

        BookimageViewColumn.setCellValueFactory(cellData -> {
            ImageView userImag = new ImageView(cellData.getValue().getBookProfileImagePath());
            userImag.setFitWidth(40);
            userImag.setFitHeight(40);
            return new SimpleObjectProperty<>(userImag);
        });

        tableVeiwUser.setItems(Users);

    }

    @FXML
    private void ShowSidebareHome(MouseEvent event) {
        setSelectedSidebar(SidebareHome, anchorePaneHome);
    }

    @FXML
    private void ShowSidebareUserMangments(MouseEvent event) {
        setSelectedSidebar(SidebareUserMangments, anchorePaneUserMangments);
    }

    @FXML
    private void ShowSidebareBookMangments(MouseEvent event) {
        setSelectedSidebar(SidebareBookMangments, anchorePaneBookMangments);
    }

    @FXML
    private void ShowSidebareStatistic(MouseEvent event) {
        setSelectedSidebar(SidebareStatistic, anchorePaneStatistic);
    }

    @FXML

    private void ShowSidebareLougout(MouseEvent event) {
        AdminStage.close();
        loginStage.show();
    }

    public void setSelectedSidebar(Label selectedLabel, AnchorPane selectedAnchorPane) {
        SidebareHome.getStyleClass().remove("selected");
        SidebareUserMangments.getStyleClass().remove("selected");
        SidebareBookMangments.getStyleClass().remove("selected");
        SidebareStatistic.getStyleClass().remove("selected");

        selectedLabel.getStyleClass().add("selected");

        //----------------------------
        anchorePaneHome.setVisible(false);
        anchorePaneUserMangments.setVisible(false);
        anchorePaneBookMangments.setVisible(false);
        anchorePaneStatistic.setVisible(false);
        selectedAnchorPane.setVisible(true);
    }

    @FXML
    private void Logout(MouseEvent event) {
        AdminStage.close();
        loginStage.show();
    }

    @FXML
    private void UploadUserImageProfile(MouseEvent event) {

        FileChooser fileChooser = new FileChooser();
        File file = fileChooser.showOpenDialog(AdminStage);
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

    }

    @FXML
    private void addUser(ActionEvent event) {
        fullNameLabelError.setText("");
        usernameLabelError.setText("");
        passwordLabelError.setText("");
        emailLabelError.setText("");
        phoneLabelError.setText("");
        profilePicterLabelError.setText("");
        roleLabelError.setText("");

        boolean hasError = false;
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
            this.imageName = "/images/img1.jpg";

        }
        if (!hasError) { // لا يوجد خطا
            boolean isFoundUser = UserExiest(usernameTf.getText(), passwordTf.getText());
            if (!isFoundUser) {
                User newUser = new User(fullNameTf.getText(), usernameTf.getText(), passwordTf.getText(), emailTf.getText(), phoneTf.getText(), roleComboBox.getValue(), this.imageName.toString());
                Users.add(newUser);
                UserDatabaseHandler.AddUser(newUser);

                tableVeiwUser.refresh();
                // ----------------------alert
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "User has Been Registerd");
                alert.showAndWait();
                //-------clear input table
                fullNameTf.clear();
                usernameTf.clear();
                passwordTf.clear();
                emailTf.clear();
                phoneTf.clear();
                this.imageName = null;
                UserProfileImage.setImage(new Image(Scenbuilderlibraymangmentsystem.class.getResourceAsStream("/images/IMG-20240821-WA0007.jpg")));

            } else {
                usernameLabelError.setText("User already exists with this username and password");
            }
        }
    }

    @FXML
    private void DeleteUser(ActionEvent event) {
        User SelectedUser = tableVeiwUser.getSelectionModel().getSelectedItem();
        if (SelectedUser != null) {
            for (User user : Users) {
                if (user.getUserName().equals(SelectedUser.getUserName())) {
                    UserDatabaseHandler.DeleteUser(user);
                    Users.remove(user);
                    fullNameTf.clear();
                    usernameTf.clear();
                    passwordTf.clear();
                    emailTf.clear();
                    phoneTf.clear();
                    this.imageName = null;
                    UserProfileImage.setImage(new Image(Scenbuilderlibraymangmentsystem.class.getResourceAsStream("/images/IMG-20240821-WA0007.jpg")));
                    if (SelectedUser.equals(Userlogin)) {
                        AdminStage.close();
                        loginStage.show();
                        break;
                    }
                }

            }
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Please Select User To delete");
            alert.showAndWait();
        }
    }

    @FXML
    private void UpdateUser(ActionEvent event) {
        User SelectedUser = tableVeiwUser.getSelectionModel().getSelectedItem();
        boolean sameUserAuth = false;
        int userIndex = 0;
        if (SelectedUser != null) {

            fullNameLabelError.setText("");
            usernameLabelError.setText("");
            passwordLabelError.setText("");
            emailLabelError.setText("");
            phoneLabelError.setText("");
            profilePicterLabelError.setText("");
            roleLabelError.setText("");

            boolean hasError = false;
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

            if (!hasError) {
                for (User user : Users) {
                    if (user.getUserName().equals(SelectedUser.getUserName())) {
                        SelectedUser = user;
                        userIndex = Users.indexOf(user);
                        if (Users.indexOf(user) == Users.indexOf(Userlogin)) {
                            sameUserAuth = true;
                        }
                        break;
                    }
                }
                boolean SameUserFound = false;
                for (User user : Users) {
                    if (SelectedUser.getUserName().equals(usernameTf.getText())) {
                        continue;
                    }
                    if (user.getUserName().equals(usernameTf.getText())) {
                        SameUserFound = true;
                        break;
                    }
                }
                if (SelectedUser != null) {
                    if (!SameUserFound) {
                        SelectedUser.setFullName(fullNameTf.getText());
                        SelectedUser.setUserName(usernameTf.getText());
                        SelectedUser.setPassword(passwordTf.getText());
                        SelectedUser.setPhone(phoneTf.getText());
                        SelectedUser.setEmail(emailTf.getText());
                        SelectedUser.setRole(roleComboBox.getValue());

                        if (this.imageName != null) {
                            SelectedUser.setProfileImagePath(profileImage[0].toString().replace("file:", ""));
                        }
                        Users.set(userIndex, SelectedUser);
                        UserDatabaseHandler.UpdateUser(SelectedUser);
                        RefreshListviewUserData(sameUserAuth);
                        Alert alert = new Alert(Alert.AlertType.INFORMATION, "User Updated");
                        alert.showAndWait();

                    } else {
                        Alert alert = new Alert(Alert.AlertType.ERROR, "The UserName is Used By aother Users");
                        alert.showAndWait();
                    }
                }
            }

        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Please Select User To Update");
            alert.showAndWait();
        }
    }

    @FXML
    private void CancelUser(ActionEvent event) {
        fullNameLabelError.setText("");
        usernameLabelError.setText("");
        passwordLabelError.setText("");
        emailLabelError.setText("");
        phoneLabelError.setText("");
        profilePicterLabelError.setText("");
        roleLabelError.setText("");

        fullNameTf.clear();
        usernameTf.clear();
        passwordTf.clear();
        emailTf.clear();
        phoneTf.clear();
        UserProfileImage.setImage(new Image(Scenbuilderlibraymangmentsystem.class.getResourceAsStream("/images/IMG-20240821-WA0007.jpg")));
        this.imageName = null;
    }

    @FXML
    private void SetUserRoleFilterTableData(ActionEvent event) {

        String Role = UserRoleFilter.getValue();
        ObservableList<User> FilterUsers = FXCollections.observableArrayList();
        FilterUsers.clear();
        for (User user : Users) {
            if (Role.equals("All")) {
                FilterUsers.add(user);
                continue;
            }
            if (user.getRole().equals(Role)) {
                FilterUsers.add(user);
            }
        }
        tableVeiwUser.setItems(FilterUsers);
    }

    @FXML
    private void SetSelectedUserToForm(MouseEvent event) {

        User user = tableVeiwUser.getSelectionModel().getSelectedItem();
        if (user != null) {

            fullNameTf.setText(user.getFullName());
            usernameTf.setText(user.getUserName());
            passwordTf.setText(user.getPassword());
            phoneTf.setText(user.getPhone());
            emailTf.setText(user.getEmail());
            roleComboBox.setValue(user.getRole());

            profileImage[0] = new Image(Scenbuilderlibraymangmentsystem.class.getResourceAsStream(user.getProfileImagePath())); // انشائت صورة
            UserProfileImage.setImage(profileImage[0]);

        }

    }

//-------------------------------------------------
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

    public void RefreshListviewUserData(boolean sameUserAuth) {
        if (sameUserAuth) {
            UserProfileImage.setImage(new Image(Scenbuilderlibraymangmentsystem.class.getResourceAsStream(Userlogin.getProfileImagePath())));
            UserProfileImage.setFitWidth(70);
            UserProfileImage.setFitHeight(70);
            UserProfileFullname.setText(Userlogin.getFullName());
        }
    }

    @FXML
    private void ShowUserProfileStage(MouseEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("/View/UserProfile.fxml"));
        Scene UserProfileScene = new Scene(root);
        SetStageData(UserProfileStage, UserProfileScene, "img1.jpg", "UserProfile", 600, 250);
        AdminStage.close();
        UserProfileStage.show();
    }

    @FXML
    private void UploadFormsBookImage(MouseEvent event) {
        FileChooser fileChooser = new FileChooser();
        File file = fileChooser.showOpenDialog(AdminStage);
        if (file != null) {
            BookImage[0] = new Image(file.toURI().toString());
            FormsBookImage.setImage(BookImage[0]);
            this.BookimageName = "/images/" + file.getName();
            try {
                saveimage(BookImage[0], file.getName());
            } catch (IOException ex) {
                Logger.getLogger(Scenbuilderlibraymangmentsystem.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    @FXML
    private void addBook(ActionEvent event) {

        titleLabelError.setText("");
        authorLabelError.setText("");
        isbnLabelError.setText("");
        publishDateLabelError.setText("");
        pageCountLabelError.setText("");
        copyCountLabelError.setText("");
        publishertLabelError.setText("");
        FormCategroyComboBoxLabelError.setText("");
        LahguagesComboBoxLabelError.setText("");
        FormsBookImageLabelError.setText("");
        isbnLabelError.setText("");

        boolean hasError = false; // از كانالمستخدم مدخل كل البيانات
        if (this.BookimageName == null) {
            FormsBookImageLabelError.setText("Image is Required");
            hasError = true;
        }
//
        if (FormCategroyComboBox.getValue() == null || FormCategroyComboBox.getValue().isEmpty()) {
            FormCategroyComboBoxLabelError.setText("Catgeory is Required");
            hasError = true;
        }
        //
        if (LahguagesComboBox.getValue() == null || LahguagesComboBox.getValue().isEmpty()) {
            LahguagesComboBoxLabelError.setText("languages  is Required");
            hasError = true;
        }

        if (titleTf.getText().isEmpty()) {
            titleLabelError.setText("title is required");
            hasError = true;
        }
        if (authorTf.getText().isEmpty()) {
            authorLabelError.setText("auther is required");
            hasError = true;
        }
        if (isbnTf.getText().isEmpty()) {
            isbnLabelError.setText(" isbn is required");
            hasError = true;
        }
        if (publishDateTf.getText().isEmpty()) {
            publishDateLabelError.setText("publishdate is required");
            hasError = true;
        }

        if (publisherTf.getText().isEmpty()) {
            publishertLabelError.setText(" publisher is required");
            hasError = true;
        }

        if (pageCountTF.getText().isEmpty()) {
            pageCountLabelError.setText(" pageCount is required");
            hasError = true;
        }
        if (copyCountTf.getText().isEmpty()) {
            copyCountLabelError.setText(" copyCount is required");
            hasError = true;
        }

        if (!hasError) { // لا يوجد خطا
            boolean isFoundBook = BookExiest(isbnTf.getText());
            if (!isFoundBook) {

                Book newBook = new Book(titleTf.getText(), authorTf.getText(), FormCategroyComboBox.getValue(),
                        isbnTf.getText(), publishDateTf.getText(), LahguagesComboBox.getValue(),
                        Integer.parseInt(pageCountTF.getText()), Integer.parseInt(copyCountTf.getText()),
                        publisherTf.getText(), this.BookimageName);
                books.add(newBook);
                BookDatabaseHandler.AddBook(newBook);
                // ----------------------alert
                tableVeiwBook.refresh();
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Book has Been Registerd");
                alert.showAndWait();

                //-------clear input table
                titleTf.clear();
                authorTf.clear();
                isbnTf.clear();
                publishDateTf.clear();
                pageCountTF.clear();
                copyCountTf.clear();
                publisherTf.clear();
                LahguagesComboBox.setValue("");
                FormCategroyComboBox.setValue("");
                this.BookimageName = null;
                FormsBookImage.setImage(new Image(Scenbuilderlibraymangmentsystem.class.getResourceAsStream("/images/WhatsApp Image 2024-09-19 at 3.28.25 PM.jpeg ")));

            } else {
                titleLabelError.setText("Book already exists with this ISBN");
            }
        }

    }

     @FXML
     private void DeleteBook(ActionEvent event) {
        Book SelectedBook = tableVeiwBook.getSelectionModel().getSelectedItem();
        if (SelectedBook != null) {
            for (Book book : books) {
                if (book.getIsban().equals(SelectedBook.getIsban())) {
                    BookDatabaseHandler.DeleteBook(book);
                    books.remove(book);
                    titleTf.clear();
                    authorTf.clear();
                    publishDateTf.clear();
                    isbnTf.clear();
                    publisherTf.clear();
                    pageCountTF.clear();
                    copyCountTf.clear();
                    FormCategroyComboBox.setValue("");
                    LahguagesComboBox.setValue("");
                    this.BookimageName = null;
                    FormsBookImage.setImage(new Image(Scenbuilderlibraymangmentsystem.class.getResourceAsStream("/images/WhatsApp Image 2024-09-19 at 3.28.25 PM.jpeg")));

                    break;
                }
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Pleas Select Book To Delete.");
            alert.showAndWait();
        }

    }

    @FXML
    private void UpdateBook(ActionEvent event) {

        titleLabelError.setText("");
        authorLabelError.setText("");
        isbnLabelError.setText("");
        publishDateLabelError.setText("");
        pageCountLabelError.setText("");
        copyCountLabelError.setText("");
        publishertLabelError.setText("");
        FormCategroyComboBoxLabelError.setText("");
        LahguagesComboBoxLabelError.setText("");
        FormsBookImageLabelError.setText("");
        isbnLabelError.setText("");

        boolean hasError = false; // از كانالمستخدم مدخل كل البيانات

//
        if (FormCategroyComboBox.getValue() == null || FormCategroyComboBox.getValue().isEmpty()) {
            FormCategroyComboBoxLabelError.setText("Catgeory is Required");
            hasError = true;
        }
        //
        if (LahguagesComboBox.getValue() == null || LahguagesComboBox.getValue().isEmpty()) {
            LahguagesComboBoxLabelError.setText("languages  is Required");
            hasError = true;
        }

        if (titleTf.getText().isEmpty()) {
            titleLabelError.setText("title is required");
            hasError = true;
        }
        if (authorTf.getText().isEmpty()) {
            authorLabelError.setText("auther is required");
            hasError = true;
        }
        if (isbnTf.getText().isEmpty()) {
            isbnLabelError.setText(" isbn is required");
            hasError = true;
        }
        if (publishDateTf.getText().isEmpty()) {
            publishDateLabelError.setText("publishdate is required");
            hasError = true;
        }

        if (publisherTf.getText().isEmpty()) {
            publishertLabelError.setText(" publisher is required");
            hasError = true;
        }

        if (pageCountTF.getText().isEmpty()) {
            pageCountLabelError.setText(" pageCount is required");
            hasError = true;
        }
        if (copyCountTf.getText().isEmpty()) {
            copyCountLabelError.setText(" copyCount is required");
            hasError = true;
        }

        if (!hasError) {
            Book SelectedBook = tableVeiwBook.getSelectionModel().getSelectedItem();
            int bookIndex = books.indexOf(SelectedBook);
            if (SelectedBook != null) {
//                for (Book book : books) {
//                    if (book.getIsban().equals(SelectedBook.getIsban())) {
////                        SelectedBook = book;
////                        bookIndex=books.indexOf(book);
////                        break;
                //   }
                //   }

                boolean SameBookFound = false;
                for (Book book : books) {
                    if (SelectedBook.getIsban().equals(book.getIsban())) {
                        continue;
                    }
                    if (book.getIsban().equals(isbnTf.getText())) {
                        SameBookFound = true;
                        break;
                    }
                }
                if (SelectedBook != null) {
                    if (!SameBookFound) {
                        SelectedBook.setTitle(titleTf.getText());
                        SelectedBook.setAuthor(authorTf.getText());
                        SelectedBook.setCatgeory(FormCategroyComboBox.getValue());
                        SelectedBook.setPublidhDate(publishDateTf.getText());
                        SelectedBook.setPublisher(publisherTf.getText());
                        SelectedBook.setIsban(isbnTf.getText());
                        SelectedBook.setLanguage(LahguagesComboBox.getValue());
                        SelectedBook.setCopyCount(Integer.parseInt(copyCountTf.getText()));
                        SelectedBook.setPageCount(Integer.parseInt(pageCountTF.getText()));
                        if (this.BookimageName != null) {
                            SelectedBook.setBookProfileImagePath(BookImage[0].toString().replace("file:", ""));
                        }
                        books.set(bookIndex, SelectedBook);
                        BookDatabaseHandler.UpdateBook(SelectedBook);
                        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Book Update.");
                        alert.showAndWait();
                    } else {
                        Alert alert = new Alert(Alert.AlertType.ERROR, "The Book Used By Isbn Book.");
                        alert.showAndWait();
                    }
                }
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Pleas Select Book To Update.");
                alert.showAndWait();
            }
        }

    }

    @FXML
    private void CancelBook(ActionEvent event) {

        titleTf.clear();
        authorTf.clear();
        publishDateTf.clear();
        isbnTf.clear();
        publisherTf.clear();
        pageCountTF.clear();
        copyCountTf.clear();
        FormCategroyComboBox.setValue("");
        LahguagesComboBox.setValue("");
        this.BookimageName = null;
        FormsBookImage.setImage(new Image(Scenbuilderlibraymangmentsystem.class.getResourceAsStream("/images/WhatsApp Image 2024-09-19 at 3.28.25 PM.jpeg")));
    }

    @FXML
    private void SetBookCategoryFilterTableData(ActionEvent event) {
        
        
        String categoryName = BookFilter.getValue();
        ObservableList<Book> FilterBook = FXCollections.observableArrayList();
        FilterBook.clear();
        for (Book b : books) {
            if (categoryName.equals("All")) {
                FilterBook.add(b);
                continue;

            }
            if (b.getCatgeory().equals(categoryName)) {
                FilterBook.add(b);
            }
        }
        tableVeiwBook.setItems(FilterBook);

    }

    @FXML
    private void ShoeAddCategoryStage(MouseEvent event) throws IOException {

        FXMLLoader stage = new FXMLLoader(getClass().getResource("/View/CategaryDashbord.fxml"));
        Parent root1 = stage.load();
        CategaryDashbordController controller = stage.getController();
        controller.setDashboardController(this);
        Scene categaryScene = new Scene(root1);
        SetStageData(CategaryMangmentStage, categaryScene, "img1.jpg", "CategaryMangmat", 600, 250);
        AdminStage.hide();
        CategaryMangmentStage.show();

    }

    public boolean BookExiest(String isban) {
        boolean userfound = false;
        for (Book book : books) {
            if (book.getIsban().equals(isban)) {
                userfound = true;
            }
        }
        return userfound;
    }

    @FXML
    private void SetSelectedBookToForm(MouseEvent event) {
        Book book = tableVeiwBook.getSelectionModel().getSelectedItem();

        if (book != null) {
            BookImage[0] = new Image(Scenbuilderlibraymangmentsystem.class.getResourceAsStream(book.getBookProfileImagePath()));
            FormsBookImage.setImage(BookImage[0]);
            FormCategroyComboBox.setValue(book.getCatgeory());
            LahguagesComboBox.setValue(book.getLanguage());
            titleTf.setText(book.getTitle());
            authorTf.setText(book.getAuthor());
            isbnTf.setText(book.getIsban());
            publishDateTf.setText(book.getPublidhDate());
            copyCountTf.setText(book.getCopyCount() + "");
            pageCountTF.setText(book.getPageCount() + "");
            publisherTf.setText(book.getPublisher());

        }
    }

    public void updateCategoryComboBoxes(ObservableList<String> updatedCategories) {
        FormCategroyComboBox.getItems().clear();
        FormCategroyComboBox.getItems().addAll(updatedCategories);

        BookFilter.getItems().clear();
        BookFilter.getItems().addAll(updatedCategories);
    }

    @FXML
    private void showLibrarianSage(MouseEvent event) throws IOException {
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/View/SubscribeDashorad.fxml"));
        Parent root = loader.load();
        SubscribeDashoradController controller = loader.getController();
        controller.setRoleFilter("Librinin");
        Scene librarianScene = new Scene(root);
        SetStageData(LibriranMainStage, librarianScene, "img1.jpg", "Users Statics", 600, 250);
        LibriranMainStage.show();
 
        /*
        Parent root = FXMLLoader.load(getClass().getResource("/View/SubscribeDashorad.fxml"));
        Scene libririnScene = new Scene(root);
        SetStageData(LibriranMainStage, libririnScene, "img1.jpg", "Users Statics", 600, 250);
        AdminStage.close();
        LibriranMainStage.show();
         */
    }

    @FXML
    private void showAdminsStage(MouseEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/View/SubscribeDashorad.fxml"));
        Parent root = loader.load();
        SubscribeDashoradController controller = loader.getController();
        controller.setRoleFilter("Admin");
        Scene adminScene = new Scene(root);
        SetStageData(AdminsMainStage, adminScene, "img1.jpg", "Users Statics", 600, 250);
        AdminsMainStage.show();
        

        /*
        Parent root = FXMLLoader.load(getClass().getResource("/View/SubscribeDashorad.fxml"));
        Scene adminScene = new Scene(root);
        SetStageData(AdminsMainStage, adminScene, "img1.jpg", "Users Statics", 600, 250);
        AdminStage.close();
        AdminsMainStage.show();
         */
    }

    @FXML
    private void showSubscribersStage(MouseEvent event) throws IOException {
        /*
        Parent root = FXMLLoader.load(getClass().getResource("/View/SubscribeDashorad.fxml"));
        Scene scribersScene = new Scene(root);
        SetStageData(SubscribersMainStage, scribersScene, "img1.jpg", "Users Statics", 600, 250);
        AdminStage.close();
        SubscribersMainStage.show();
         */
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/View/SubscribeDashorad.fxml"));
        Parent root = loader.load();
        SubscribeDashoradController controller = loader.getController();
        controller.setRoleFilter("AllSubscriber");
        Scene subscribersScene = new Scene(root);
        SetStageData(SubscribersMainStage, subscribersScene, "img1.jpg", "Users Statics", 600, 250);
        SubscribersMainStage.show();
        
    }

    @FXML
    private void showLUsersSage(MouseEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/View/SubscribeDashorad.fxml"));
        Parent root = loader.load();
        SubscribeDashoradController controller = loader.getController();
        controller.setRoleFilter("User");
        Scene userScene = new Scene(root);
        SetStageData(UserMainStage, userScene, "img1.jpg", "Users Statics", 600, 250);
        UserMainStage.show();
         

        /*
        Parent root = FXMLLoader.load(getClass().getResource("/View/SubscribeDashorad.fxml"));
        Scene userScene = new Scene(root);
        SetStageData(UserMainStage, userScene, "img1.jpg", "Users Statics", 600, 250);
        AdminStage.close();
        UserMainStage.show();
         */
    }

    //--------------------------------------------------------------------------------------------------------
    public void calculateSubsriberCounts() {
        int userCount = 0;
        int librarianCount = 0;
        int adminCount = 0;

        for (User user : Users) {
            if (user.getRole().equals("User")) {
                userCount++;
            } else if (user.getRole().equals("Librinin")) {
                librarianCount++;
            } else if (user.getRole().equals("Admin")) {
                adminCount++;
            }
        }
        int totalCount = userCount + librarianCount + adminCount;
        userNumber.setText("" + userCount);
        librarianNumber.setText("" + librarianCount);
        adminNumber.setText("" + adminCount);
        subscribersNumber.setText("" + totalCount);
    }

}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 *
 * @author hp
 */
public class User {

    private int id;
    private StringProperty fullName = new SimpleStringProperty();
    private String username;
    private String password;
    private String email;
    private String phone;
    private String role;
    private StringProperty profileImagePath = new SimpleStringProperty();

    public User(String fullName, String username, String password, String email, String phone, String role, String profileImagePath) {
        this.fullName.set(fullName);
        this.username = username;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.profileImagePath.set(profileImagePath);
    }

    public User(int id, String fullName, String username, String password, String email, String phone, String role, String profileImagePath) {
        this.id = id;
        this.fullName.set(fullName);
        this.username = username;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.profileImagePath.set(profileImagePath);
    }

    public String getFullName() {
        return fullName.get();
    }

    public void setFullName(String fullName) {
        this.fullName.set(fullName);
    }

    public StringProperty FullNameProparty() {
        return this.fullName;
    }

    public String getUserName() {
        return username;
    }

    public void setUserName(String userName) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRole() {
        return role;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public StringProperty ProfileImagePathProperty() {
        return this.profileImagePath;
    }

    public String getProfileImagePath() {
        return profileImagePath.get();
    }

    public void setProfileImagePath(String profileImagePath) {
        this.profileImagePath.set(profileImagePath);
    }

}

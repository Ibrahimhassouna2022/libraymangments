/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Database;

import com.mysql.jdbc.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author hp
 */
public class DatabaseConnection {
    
    
    public static Connection conn = null; //لانشاء اتصال بداتا بيز
    //مسوؤل عن اتصال بقاعدة البيانات

    public static void loadDriver() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Driver Not Found:" + e.getMessage());
        }
    }

    //بداية الاتصال بقاعدة البيانات الشغل
    public static Connection getInstance() {
        if (conn == null) {
            try {
                loadDriver();
                conn = (Connection) DriverManager.getConnection("jdbc:mysql://127.0.0.1/librarymangmentsystem", "root", "");
                JOptionPane.showMessageDialog(null, "Connection Establish:");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Driver Faild:" + e.getMessage());
            }
        }
        return conn;
    }
    
    //----------------------------------
    /*
   CREATE TABLE users(
id INT PRIMARY KEY AUTO_INCREMENT,
    fullName TEXT,
    username TEXT,
    password TEXT,
    email TEXT,
    phone TEXT,
    role TEXT,
    profileImagePath TEXT,
    UNIQUE KEY (username(100))
)
    
    
     CREATE TABLE book(     
id int(2)  PRIMARY KEY AUTO_INCREMENT,
Title varchar(255),
Author  varchar(255),
Catgeory  varchar(255),
Isban varchar(255),
PublidhDate varchar(255),
language varchar(255),
PageCount int(10),
CopyCount int(10),
publisher  varchar(255),
BookImagePath  varchar(255)
)
    
  CREATE TABLE BorrowDetaiels(    
userId int(2),
userImage varchar(255),
BookId int(2),
bookTitle  varchar(255),
bookImage varchar(255),
status varchar(255) ,
 PRIMARY KEY(userId,BookId) 
)
*/

}
/*
CREATE TABLE userprofile(
id int AUTO_INCREMENT,
userid int(5),
name varchar(255)

)
CREATE TABLE car (
    id INT AUTO_INCREMENT PRIMARY KEY,
    brand VARCHAR(50) NOT NULL,
    image VARCHAR(255),
    color VARCHAR(20) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    model VARCHAR(50) NOT NULL
);
*/
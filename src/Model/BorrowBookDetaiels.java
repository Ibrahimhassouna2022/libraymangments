/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import java.time.LocalDate;

/**
 *
 * @author hp
 */
public class BorrowBookDetaiels {

    private int userId;
    private String userName;
    private String userImage;
    private int BookId;
    private String bookTitle;
    private String bookImage;
    private String status;
    
     private LocalDate returnDate;

    public BorrowBookDetaiels(int userId, String userName, String userImage, int BookId, String bookTitle, String bookImage, String status ) {
        this.userId = userId;
        this.userName = userName;
        this.userImage = userImage;
        this.BookId = BookId;
        this.bookTitle = bookTitle;
        this.bookImage = bookImage;
        this.status = status;
        
         this.returnDate = null;
    }

    public BorrowBookDetaiels() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

   
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserImage() {
        return userImage;
    }

    public void setUserImage(String userImage) {
        this.userImage = userImage;
    }

    public int getBookId() {
        return BookId;
    }

    public void setBookId(int BookId) {
        this.BookId = BookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getBookImage() {
        return bookImage;
    }

    public void setBookImage(String bookImage) {
        this.bookImage = bookImage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
     public void setReturnDateToCurrentDateIfNull() {
        if (this.returnDate == null) {
            this.returnDate = LocalDate.now();
        }
    }
}

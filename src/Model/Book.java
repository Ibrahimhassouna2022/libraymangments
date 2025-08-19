/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

/**
 *
 * @author hp
 */
public class Book {
    private int id;
    private String Title;
    private String Author;
    private String Catgeory;
    private String Isban;
    private String PublidhDate;
    private String language;
    private int PageCount;
    private int CopyCount;
    private String publisher;
    private String BookImagePath;

    public Book(int id, String Title, String Author, String Catgeory, String Isban, String PublidhDate, String language, int PageCount, int CopyCount, String publisher, String BookImagePath) {
        this.id = id;
        this.Title = Title;
        this.Author = Author;
        this.Catgeory = Catgeory;
        this.Isban = Isban;
        this.PublidhDate = PublidhDate;
        this.language = language;
        this.PageCount = PageCount;
        this.CopyCount = CopyCount;
        this.publisher = publisher;
        this.BookImagePath = BookImagePath;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBookImagePath() {
        return BookImagePath;
    }

    public void setBookImagePath(String BookImagePath) {
        this.BookImagePath = BookImagePath;
    }

    public String getBookProfileImagePath() {
        return BookImagePath;
    }

    public void setBookProfileImagePath(String BookImagePath) {
        this.BookImagePath = BookImagePath;
    }

    public Book(String Title, String Author, String Catgeory, String Isban, String PublidhDate, String language, int PageCount, int CopyCount, String publisher,String BookImagePath) {
        this.Title = Title;
        this.Author = Author;
        this.Catgeory = Catgeory;
        this.Isban = Isban;
        this.PublidhDate = PublidhDate;
        this.language = language;
        this.PageCount = PageCount;
        this.CopyCount = CopyCount;
        this.publisher = publisher;
                this.BookImagePath = BookImagePath;

    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String Title) {
        this.Title = Title;
    }

    public String getAuthor() {
        return Author;
    }

    public void setAuthor(String Author) {
        this.Author = Author;
    }

    public String getCatgeory() {
        return Catgeory;
    }

    public void setCatgeory(String Catgeory) {
        this.Catgeory = Catgeory;
    }

    public String getIsban() {
        return Isban;
    }

    public void setIsban(String Isban) {
        this.Isban = Isban;
    }

    public String getPublidhDate() {
        return PublidhDate;
    }

    public void setPublidhDate(String PublidhDate) {
        this.PublidhDate = PublidhDate;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getPageCount() {
        return PageCount;
    }

    public void setPageCount(int PageCount) {
        this.PageCount = PageCount;
    }

    public int getCopyCount() {
        return CopyCount;
    }

    public void setCopyCount(int CopyCount) {
        this.CopyCount = CopyCount;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
     
}

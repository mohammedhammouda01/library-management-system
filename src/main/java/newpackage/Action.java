/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

/**
 *
 * @author mohammed
 */
public class Action {

    enum Type { ADD_BOOK, BORROW, RETURN, JOIN_WAITLIST }

    private Type type;
    private Book2 book;
    private String user;

    public Action(Type type, Book2 book, String user) {
        this.type = type;
        this.book = book;
        this.user = user;
    }

    public Type getType() {
        return type;
    }

    public Book2 getBook() {
        return book;
    }

    public String getUser() {
        return user;
    }
}

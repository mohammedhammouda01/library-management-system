/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

/**
 *
 * @author mohammed
 */

class Request {
    enum Type { BORROW, RETURN }

    private Type type;
    private int bookId;
    private String user;

    public Request(Type type, int bookId, String user) {
        this.type = type;
        this.bookId = bookId;
        this.user = user;
    }

    public Type getType() { return type; }
    public int getBookId() { return bookId; }
    public String getUser() { return user; }

    @Override
    public String toString() {
        return String.format("Request: %s | Book ID: %s | User: %s", type, bookId, user);
    }
}




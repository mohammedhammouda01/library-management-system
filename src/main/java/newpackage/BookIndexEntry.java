/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

/**
 *
 * @author mohammed
 */
public class BookIndexEntry {

  
    public Book2 bookRef;

    public BookIndexEntry(Book2 book) {
        this.bookRef = book;
    }

    // ضروري للـ BST
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookIndexEntry)) return false;
        BookIndexEntry other = (BookIndexEntry) o;
        return this.bookRef.getId() == other.bookRef.getId();
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(bookRef.getId());
    }

    @Override
    public String toString() {
        return bookRef.toString();
    }
}

    


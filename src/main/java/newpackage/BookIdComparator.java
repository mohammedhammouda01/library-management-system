/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

/**
 *
 * @author mohammed
 */

import java.util.Comparator;

public class BookIdComparator implements Comparator<BookIndexEntry> {
    @Override
    public int compare(BookIndexEntry a, BookIndexEntry b) {
        return Integer.compare(a.bookRef.getId(), b.bookRef.getId());
    }
}


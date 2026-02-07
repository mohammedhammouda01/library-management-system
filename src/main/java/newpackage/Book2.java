/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

/**
 *
 * @author mohammed
 */
import java.util.*;

public class Book2 {
    private int id;
    private String title;
    private boolean isBorrowed;
    private LinkedList<String> waitlist;

    public Book2(int id, String title) {
        this.id = id;
        this.title = title;
        this.isBorrowed = false;
        this.waitlist = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void borrow() {
        isBorrowed = true;
    }

    public void returned() {
        isBorrowed = false;
    }

    public LinkedList<String> getWaitlist() {
        return waitlist;
    }

    public void addToWaitlist(String user) {
        if (!waitlist.contains(user)) {
            waitlist.add(user);
        }
    }

    public String popWaitlist() {
        if (!waitlist.isEmpty()) {
            return waitlist.removeFirst();
        }
        return null;
    }

    public void removeFromWaitlist(String user) {
        waitlist.remove(user);
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Title: %s | Status: %s", id, title, isBorrowed ? "Borrowed" : "Available");
    }
}


package com.Library_Management_System_Maven;

public class BookView {
    public void display(int id, String name, String author) {
        System.out.println("Book Details");
        System.out.println("Book Id: " + id);
        System.out.println("Book Name: " + name);
        System.out.println("Author: " + author);
    }
}

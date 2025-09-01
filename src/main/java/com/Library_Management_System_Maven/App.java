package com.Library_Management_System_Maven;



public class App {
    public static void main(String[] args) {
        Books book = new Books(1, "AJP", "XYZ");
        BookView view = new BookView();
        BookController controller = new BookController(book, view);
        controller.updateView();   // ✅ This will work now
    }
}

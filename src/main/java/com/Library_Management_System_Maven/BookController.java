package com.Library_Management_System_Maven;

public class BookController {
	
	    private Books model;
	    private BookView view;

	    public BookController(Books model, BookView view) {
	        this.model = model;
	        this.view = view;
	    }

	    public void setBookId(int id) {
	        model.setBid(id);
	    }

	    public int getBookId() {
	        return model.getBid();
	    }

	    public void setBookName(String name) {
	        model.setBname(name);
	    }

	    public String getBookName() {
	        return model.getBname();
	    }

	    public void setAuthor(String author) {
	        model.setAuthor(author);
	    }

	    public String getAuthor() {
	        return model.getAuthor();
	    }

	    public void updateView() {
	        view.display(model.getBid(), model.getBname(), model.getAuthor());
	    }

		
	}



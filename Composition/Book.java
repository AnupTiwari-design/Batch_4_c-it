package Composition;

public class Book {
	
	String title;
    String author;
    
    Book(String title,String author){
    	this.title=title;
    	this.author=author;
    }
    void showbook() {
    	System.out.println("title = "+title);
    	System.out.println("Author = "+author);
    }

}

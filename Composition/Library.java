package Composition;

public class Library {
	
	Book b;
	Library(String title,String author){
		b=new Book(title,author);
	}
	void showLibrary() {
		System.out.println("Libray Contains");
		b.showbook();
		
	}
	public static void main(String[] args) {
		Library ob=new Library("JAVA","Anup");
		ob.showLibrary();
	}

}

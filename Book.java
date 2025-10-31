package obectsInJava;

public class Book {

	static String libraryName;
	String title;
	String author;
	public void displayInfo() {
		System.out.println("Library Name:"+libraryName);
		System.out.println("Book title: "+title);
		System.out.println("Book Author: "+author);
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		libraryName="City Public Library";
		Book book1=new Book();
		Book book2=new Book();
		book1.title="The Great Gatsby";
		book1.author="F. Scott Fitzgerald";
		book2.title="1984";
		book2.author="George Orwell";
		System.out.println("Book-1 details:");
		book1.displayInfo();
		System.out.println("Book-2 details:");
		book2.displayInfo();

	}

}

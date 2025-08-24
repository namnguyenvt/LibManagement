/*
Student ID: 22069149
Name: Nam Nguyen
Campus: Parramatta South
Tutor Name: Peter Macgregor
Class Day: Wednesday
Class Time: 3pm-5pm
*/

public class Book_22069149 {
	private String Title;
	private String Author;
	private String ISBN;
	private boolean Availability;
	
	public Book_22069149(String bookTitle, String bookAuthor, String ISBN_ID, boolean isAvailable) {
		this.Title = bookTitle;
		this.Author = bookAuthor;
		this.ISBN = ISBN_ID;
		this.Availability = isAvailable;
	}
	
	// Getter Methods
	public String getTitle() {
		return Title;
	}
	
	public String getAuthor() {
		return Author;
	}
	
	public String getISBN() {
		return ISBN;
	}
	
	public boolean getAvailability() {
		return Availability;
	}
	
	// Setter Methods
	public void setTitle(String bookTitle) {
		Title = bookTitle;
	}
	
	public void setAuthor(String bookAuthor) {
		Author = bookAuthor;
	}
	
	public void setISBN(String ISBN_ID) {
		ISBN = ISBN_ID;
	}
	
	public void setAvailability(boolean isAvailable) {
		Availability = isAvailable;
	}
	
	// Methods to do some function
	public void checkoutBook() {
		Availability = false;
	}
	
	public void returnBook() {
		Availability = true;
	}
	
//	@Override
//	public String toString() {
//		return 
//	}
}
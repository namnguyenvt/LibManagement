/*
Student ID: 22069149
Name: Nam Nguyen
Campus: Parramatta South
Tutor Name: Peter Macgregor
Class Day: Wednesday
Class Time: 3pm-5pm
*/
public class BorrowObject_22069149 {
	private Book_22069149 Book;
	private Patron_22069149 Patron;
	private String borrowDate;
	private String dueDate;
	
	public BorrowObject_22069149(Book_22069149 Book, Patron_22069149 Patron, String borrowDate, String dueDate) {
		this.Book = Book;
		this.Patron = Patron;
		this.borrowDate = borrowDate;
		this.dueDate = dueDate;
	}
	
	//Getter Methods
	public Book_22069149 getBook() {
		return Book;
	}
	
	public Patron_22069149 getPatron() {
		return Patron;
	}
	
	public String getBorrowDate() {
		return borrowDate;
	}
	
	public String getDueDate() {
		return dueDate;
	}
	public void displayLoanInfo() {
        System.out.println("Patron: " + Patron.getPatronName() + " (" + Patron.getPatronID() + ")");
        System.out.println("Book Title: " + Book.getTitle());
        System.out.println("Borrow Date: " + borrowDate);
        System.out.println("Due Date: " + dueDate);
    }

	public String getTitle() {
		// TODO Auto-generated method stub
		return Book.getTitle();
	}
}

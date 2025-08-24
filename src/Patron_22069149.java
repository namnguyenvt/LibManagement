/*
Student ID: 22069149
Name: Nam Nguyen
Campus: Parramatta South
Tutor Name: Peter Macgregor
Class Day: Wednesday
Class Time: 3pm-5pm
*/

public class Patron_22069149 {
	private String patronName;
	private String patronID;
	private int numOfBooksBorrowed;
	
	public Patron_22069149(String patronName, String patronID, int numOfBooksBorrowed) {
		this.patronName = patronName;
		this.patronID = patronID;
		this.numOfBooksBorrowed = 0;
	}
	
	// Getter methods
	public String getPatronName() {
		return patronName;
	}
	
	public String getPatronID() {
		return patronID;
	}
	
	public int getNumOfBooksBorrowed() {
		return numOfBooksBorrowed;
	}
	
	// Setter methods
	public void setPatronName(String patronName) {
		this.patronName = patronName;
	}
	
	public void setPatronID(String patronID) {
		this.patronID = patronID;
	}
	
	public void setNumOfBooksBorrowed(int numOfBooksBorrowed) {
		this.numOfBooksBorrowed = numOfBooksBorrowed;
	}
	
	// Methods to do some function
	public void borrowedBook() {
		numOfBooksBorrowed++;
	}
	
	public void returnBook() {
		numOfBooksBorrowed--;
	}
	
	@Override
	public String toString() {
		return "Patron Name: " + patronName + "\nPatron ID: " + patronID + "\nNumber of Books were borrowed: " + numOfBooksBorrowed;
	}
}
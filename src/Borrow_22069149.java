/*
Student ID: 22069149
Name: Nam Nguyen
Campus: Parramatta South
Tutor Name: Peter Macgregor
Class Day: Wednesday
Class Time: 3pm-5pm
*/

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class Borrow_22069149 {
	
	public static ArrayList<Patron_22069149> PatronList = new ArrayList<>();
	public static ArrayList<Book_22069149> BookList = new ArrayList<>();
	public static ArrayList<BorrowObject_22069149> BorrowList = new ArrayList<>();
	
	// Initialize scanner for input
	public static Scanner scanner = new Scanner(System.in);
	
	// This String value that use for store a line of String data in csv files 
	public static String line = "";
	
	public static void main(String[] args) {
		// Initialize variables
		String option;
		boolean inProgram = true;

		readBookListCSVFile();
		readPatronListCSVFile();
		
		while (inProgram) {
			System.out.println("");
			System.out.println("===========================");
			System.out.println("Main menu:");
			System.out.println("===========================");
			System.out.println("1. Patron Management");
			System.out.println("2. Book Managment");
			System.out.println("3. Loans Management");
			System.out.println("4. Exit Program");
			System.out.println("============================");
			System.out.print("Please enter the option above: ");
			
			option = scanner.next();
			
			if (option.equals("1")) {
				PatronManagement();
			} else if (option.equals("2")) {
				BookManagement();
			} else if (option.equals("3")) {
				LoansManagement();
			} else if (option.equals("4")) {
				taskBeforeExitProgram();
				inProgram = false;
			}
		}
	}
	
	// Read book list csv file and store into array of object and array list
	public static void readBookListCSVFile() {
		// Read csv files, the path may different in other device so please check carefully before run the program
		String bookPath = "C:\\Code\\WSU\\PT-github-namnguyenvt\\PTSpring24\\project-namnguyenvt\\txtFiles\\booklist.csv";
		
		try {
			BufferedReader Booksbr = new BufferedReader(new FileReader(bookPath));
			
			while ((line = Booksbr.readLine()) != null) {
				String[] bookValues = line.split(",");
				
				// Create a new object for Book 
				String bookTitle = bookValues[0];
				String bookAuthor = bookValues[1];
				String ISBN_ID = bookValues[2];
				boolean isAvailable = Boolean.parseBoolean(bookValues[3]);
				
				Book_22069149 Book = new Book_22069149(bookTitle, bookAuthor, ISBN_ID, isAvailable);
				
				//Store the Book object in the array
				BookList.add(Book);
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	// Read patron list csv file and store into array of object and array list
	public static void readPatronListCSVFile() {
		// Read csv files, the path may different in other device so please check carefully before run the program
		String patronPath = "C:\\Code\\WSU\\PT-github-namnguyenvt\\PTSpring24\\project-namnguyenvt\\txtFiles\\patronList.csv";
		
		try {
			BufferedReader Patronsbr = new BufferedReader(new FileReader(patronPath));
			
			while ((line = Patronsbr.readLine()) != null) {
				String[] patronValues = line.split(",");
				
				// Create a new object for Patron
				String patronName = patronValues[0];
				String patronID = patronValues[1];
				int numOfBooksBorrowed = Integer.parseInt(patronValues[2]);
				
				Patron_22069149 Patron = new Patron_22069149(patronName, patronID, numOfBooksBorrowed);
				
				//Store the Patron object in the array
				PatronList.add(Patron);
			}
		
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	// List of Primary Function
	public static void PatronManagement() {
		boolean inTask = true;
		String option;
		
		while (inTask) {
			System.out.println("");
			System.out.println("===========================");
			System.out.println("Current menu: Patron Management");
			System.out.println("===========================");
			System.out.println("1. Search Patron");
			System.out.println("2. Add Patron");
			System.out.println("3. Exit Sub Menu");
			System.out.println("============================");
			System.out.print("Please enter the option above: ");
			
			option = scanner.next();
			
			if (option.equals("1")) {
				searchPatron();
			} else if (option.equals("2")) {
				addPatron();
			} else if (option.equals("3")) {
				inTask = false;
			}
		}
	}
	
	public static void BookManagement() {
		boolean inTask = true;
		String option;
		
		while (inTask) {
			System.out.println("");
			System.out.println("===========================");
			System.out.println("Current menu: Book Management");
			System.out.println("===========================");
			System.out.println("1. Check Availability");
			System.out.println("2. Add Book");
			System.out.println("3. Remove Book");
			System.out.println("4. Exit Sub Menu");
			System.out.println("============================");
			System.out.print("Please enter the option above: ");
			
			option = scanner.next();
			
			if (option.equals("1")) {
				checkAvailability();
			} else if (option.equals("2")) {
				addBook();
			} else if (option.equals("3")) {
				removeBook();
			} else if (option.equals("4")) {
				inTask = false;
			}
		}
	}
	
	public static void LoansManagement() {
		boolean inTask = true;
		String option;
		
		while (inTask) {
			System.out.println("");
			System.out.println("===========================");
			System.out.println("Current menu: Loans Management");
			System.out.println("===========================");
			System.out.println("1. Loan Book");
			System.out.println("2. Return Book");
			System.out.println("3. Exit Sub Menu");
			System.out.println("============================");
			System.out.print("Please enter the option above: ");
			
			option = scanner.next();
			
			if (option.equals("1")) {
				loanBook();
			} else if (option.equals("2")) {
				returnBook();
			} else if (option.equals("3")) {
				inTask = false;
			}
		}
	}
	
	public static void taskBeforeExitProgram() {
		String filePath = "C:\\Code\\WSU\\PT-github-namnguyenvt\\PTSpring24\\project-namnguyenvt\\txtFiles\\borrowedBooks.csv";
		
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
	        
	        // Write header for the file
	        writer.write("Book Title,Book Author,ISBN,Is Available,Patron Name,Patron ID,Number of Books Borrowed\n");

	        // Loop through both BookList and PatronList to write data into the file
	        for (BorrowObject_22069149 borrow : BorrowList) {
	            Book_22069149 book = borrow.getBook();
	            Patron_22069149 patron = borrow.getPatron();
	            
	            // Write Book and Patron details in a CSV format
	            writer.write(book.getTitle() + "," + book.getAuthor() + "," + book.getISBN() + "," + book.getAvailability() 
	                + "," + patron.getPatronName() + "," + patron.getPatronID() + "," + patron.getNumOfBooksBorrowed() + "\n");
	        }
	        
	        for (Book_22069149 book : BookList) {
	            
	            // Write Book details in a CSV format
	            writer.write(book.getTitle() + "," + book.getAuthor() + "," + book.getISBN() + "," + book.getAvailability() + "\n");
	        }
	        
	        for (Patron_22069149 patron : PatronList) {
	            
	            // Write Patron details in a CSV format
	            writer.write(patron.getPatronName() + "," + patron.getPatronID() + "," + patron.getNumOfBooksBorrowed() + "\n");
	        }
	        

	        System.out.println("Data successfully written to borrowedBooks.csv");
	        
	    } catch (IOException e) {
	        System.out.println("An error occurred while writing to the file.");
	        e.printStackTrace();
	    }
	}
	
	// List of Secondary Function
	// List of Secondary Function of Patron Management
	public static void searchPatron() {
		System.out.println("");
		System.out.print("Enter the Patron ID to search: ");
		String searchPatronID = scanner.next().trim();
		System.out.println("");
		
		boolean found = false;
		for (Patron_22069149 patron : PatronList) {
	        if (patron.getPatronID().equals(searchPatronID)) {
	            System.out.println("Patron found: ");
	            System.out.println(patron); // This will call the toString() method to display details
	            found = true;
	            break;
	        }
	    }

	    if (!found) {
	        System.out.println("No Patron found with ID: " + searchPatronID);
	    }
	}
	
	public static void addPatron() {
		scanner.nextLine();
		
		System.out.println("");
		System.out.print("Enter the Patron Name: ");
		String patronName = scanner.nextLine();
		
		System.out.println("");
		System.out.print("Enter the Patron ID: ");
		String patronID = scanner.nextLine();
		
		System.out.println("");
		System.out.print("Enter the number of book new Patron borrowed: ");
		int numOfBooksBorrowed = scanner.nextInt();
		
		System.out.println("");
		Patron_22069149 newPatron = new Patron_22069149(patronName, patronID, numOfBooksBorrowed);
		
		PatronList.add(newPatron);
		
		System.out.println("Adding new Patron successfully");
	}
	
	// List of Secondary Function of Book Management
	public static void checkAvailability() {
		scanner.nextLine();
		
		System.out.print("Enter the book title or Author to check the availability: ");
		String availabilitySearch = scanner.nextLine();
		
		boolean found = false;
		
		for (Book_22069149 book : BookList) {
			if (book.getTitle().equalsIgnoreCase(availabilitySearch) || book.getAuthor().equalsIgnoreCase(availabilitySearch)) {
				found = true;
				if (book.getAvailability()) {
					System.out.println("The book " + book.getTitle() + " is available.");
					System.out.println("Author: " + book.getAuthor());
					System.out.println("ISBN: " + book.getISBN());
					System.out.println("Availability: " + book.getAvailability()); 
				} else {
					System.out.println("The book " + book.getTitle()+ " is currently borrowed.");
				}
			}
		}
		
		if (!found) {
			System.out.println("This book is not found in the system.");
		}
	}
	
	public static void addBook() {
		scanner.nextLine();
		
		System.out.println("");
		System.out.print("Enter the Book Name: ");
		String bookTitle = scanner.nextLine();
		
		System.out.println("");
		System.out.print("Enter the Author Name: ");
		String bookAuthor = scanner.nextLine();
		
		System.out.println("");
		System.out.print("Enter the ISBN ID of the Book: ");
		String ISBN_ID = scanner.nextLine();
		
		System.out.println("");
		System.out.print("Enter the availability of the Book: ");
		boolean isAvailable = scanner.nextBoolean();
		
		System.out.println("");
		Book_22069149 newBook = new Book_22069149(bookTitle, bookAuthor, ISBN_ID, isAvailable);
		
		BookList.add(newBook);
		
		System.out.println("Adding new Book successfully");
	}
	
	public static void removeBook() {
		scanner.nextLine();
		
		System.out.print("Enter the Book Title or Author to remove from the system: ");
		String bookTitleOrAuthor = scanner.nextLine();
		
		boolean found = false;
		
		for (Book_22069149 book : BookList) {
			if (book.getTitle().equalsIgnoreCase(bookTitleOrAuthor) || book.getAuthor().equalsIgnoreCase(bookTitleOrAuthor)) {
				found = true;
				BookList.remove(book);
			}
		}
		
		if (!found) {
			System.out.println("This book is not found in the system.");
		}
	}
	
	// List of Secondary Function of Loans Management
	// Method to loan a book to a patron
    public static void loanBook() {
        System.out.println("Loan Book");

        // Search for Patron by ID
        System.out.print("Enter Patron ID: ");
        String patronID = scanner.next();
        Patron_22069149 patron = searchPatronByID(patronID);

        if (patron == null) {
            System.out.println("Patron not found.");
            return;
        }

        // Search for Book by Title and Author
        System.out.print("Enter Book Title: ");
        String bookTitle = scanner.next();
        System.out.print("Enter Book Author: ");
        String bookAuthor = scanner.next();
        Book_22069149 book = searchBookByTitleAndAuthor(bookTitle, bookAuthor);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        // Check if book is available
        if (!book.getAvailability()) {
            System.out.println("The book is currently not available.");
            return;
        }

        // Book the loan
        book.setAvailability(false);  // Mark the book as not available
        LocalDate loanDate = LocalDate.now();
        LocalDate dueDate = loanDate.plusDays(21);  // Set due date to 21 days from now
        BorrowObject_22069149 newBorrow = new BorrowObject_22069149(book, patron, loanDate.toString(), dueDate.toString());
        
        // Add the loan to the LoanList
        patron.borrowedBook();
        BorrowList.add(newBorrow);

        System.out.println("Book loaned successfully!");
        System.out.println("Loan Date: " + loanDate);
        System.out.println("Due Date: " + dueDate);
    }
    
 // Method to return a book from a patron
    public static void returnBook() {
        System.out.println("Return Book");

        // Search for Patron by ID
        System.out.print("Enter Patron ID: ");
        String patronID = scanner.next();
        Patron_22069149 patron = searchPatronByID(patronID);

        if (patron == null) {
            System.out.println("Patron not found.");
            return;
        }

        // Search for Book by Title (the book the patron wants to return)
        System.out.print("Enter Book Title: ");
        String bookTitle = scanner.next();
        
        BorrowObject_22069149 loan = searchLoanByPatronAndBookTitle(patron, bookTitle);

        if (loan == null) {
            System.out.println("No loan found for the book with the provided Patron ID.");
            return;
        }

        // Mark the book as available again
        Book_22069149 book = searchBookByTitleAndAuthor(loan.getTitle(), loan.getBook().getAuthor());
        if (book != null) {
            book.setAvailability(true);
        }

        // Remove the loan from LoanList
        patron.returnBook();
        BorrowList.remove(loan);
        System.out.println("Book returned successfully!");
    }

    // Method to search for a loan by Patron and Book Title
    public static BorrowObject_22069149 searchLoanByPatronAndBookTitle(Patron_22069149 patron, String bookTitle) {
        for (BorrowObject_22069149 loan : BorrowList) {
            if (loan.getPatron().equals(patron) && loan.getTitle().equalsIgnoreCase(bookTitle)) {
                return loan;
            }
        }
        return null;
    }

    // Method to search for a patron by ID
    public static Patron_22069149 searchPatronByID(String patronID) {
        for (Patron_22069149 patron : PatronList) {
            if (patron.getPatronID().equals(patronID)) {
                return patron;
            }
        }
        return null;
    }

    // Method to search for a book by title and author
    public static Book_22069149 searchBookByTitleAndAuthor(String title, String author) {
        for (Book_22069149 book : BookList) {
            if (book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author)) {
                return book;
            }
        }
        return null;
    }
}

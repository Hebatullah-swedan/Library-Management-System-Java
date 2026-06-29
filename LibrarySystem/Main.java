package LibrarySystem;

import java.util.Scanner;

public class Main {

   public static void main(String[] args) {
       Library library = new Library();
       Scanner scanner = new Scanner(System.in);
       int choice;
       
       do {
           System.out.println("-----------------------------------------------------------------");
           System.out.print("1. Add Book\t\t\t");
           System.out.println("2. Add Member\t\t-");
           System.out.print("3. Add Librarian\t\t");
           System.out.println("4. Borrow Book\t\t-");
           System.out.print("5. Display Books\t\t");
           System.out.println("6. Display Members\t-");
           System.out.print("7. Display Librarians\t\t");
           System.out.println("8. Display Borrowing History-");
           System.out.print("9. Delete Book\t\t\t");
           System.out.println("10. Edit Book\t\t-");
           System.out.println("0. Exit\t\t\t\t\t\t\t-");
           System.out.println("-----------------------------------------------------------------");
           
           System.out.print("Enter your choice: ");
           choice = scanner.nextInt();
           scanner.nextLine();
           
           switch (choice) {
               case 1:
                   addBook(library, scanner);
                   break;
               case 2:
                   addMember(library, scanner);
                   break;
               case 3:
                   addLibrarian(library, scanner);
                   break;
               case 4:
                   borrowBook(library, scanner);
                   break;
               case 5:
                   displayBooks(library);
                   break;
               case 6:
                   displayMembers(library);
                   break;
               case 7:
                   displayLibrarians(library);
                   break;
               case 8:
                   displayBorrowingHistory(library);
                   break;
               case 9:
                   deleteBook(library, scanner);
                   break;
               case 10:
                   editBook(library, scanner);
                   break;
           }
       } while(choice != 0);
       
       System.out.print("Thank you for using the library system. ");
   }

   private static void addBook(Library library, Scanner scanner) {
       System.out.print("Enter book title: ");
       String title = scanner.nextLine();
       System.out.print("Enter book author: ");
       String author = scanner.nextLine();
       System.out.print("Enter book publication date: ");
       String publicationDate = scanner.nextLine();
       System.out.print("Enter book status: ");
       String status = scanner.nextLine();
       
       Book book = new Book(title, author, publicationDate, status);
       library.addBook(book);
       System.out.println("Book added successfully.");
   }

   private static void addMember(Library library, Scanner scanner) {
       System.out.print("Enter member name: ");
       String name = scanner.nextLine();
       System.out.print("Enter member email: ");
       String email = scanner.nextLine();
       System.out.print("Enter member subscription status: ");
       String subscriptionStatus = scanner.nextLine();
       
       Member member = new Member(name, email, subscriptionStatus);
       library.addMember(member);
       System.out.println("Member added successfully.");
   }

   private static void addLibrarian(Library library, Scanner scanner) {
       System.out.print("Enter librarian username: ");
       String username = scanner.nextLine();
       System.out.print("Enter librarian password: ");
       String password = scanner.nextLine();
       
       Librarian librarian = new Librarian(username, password);
       library.addLibrarian(librarian);
       System.out.println("Librarian added successfully.");
   }

   private static void borrowBook(Library library, Scanner scanner) {
       System.out.print("Enter book title: ");
       String title = scanner.nextLine();
       System.out.print("Enter member name: ");
       String name = scanner.nextLine();
       System.out.print("Enter borrow date: ");
       String borrowDate = scanner.nextLine();
       System.out.print("Enter return date: ");
       String returnDate = scanner.nextLine();
       
       Book book = null;
       for (Book b : library.getBooks()) {
           if (b.getTitle().equals(title)) {
               book = b;
               break;
           }
       }
       
       if (book == null) {
           System.out.println("Book not found.");
           return;
       }
       
       Member member = null;
       for (Member m : library.getMembers()) {
           if (m.getName().equals(name)) {
               member = m;
               break;
           }
       }
       
       if (member == null) {
           System.out.println("Member not found.");
           return;
       }
       
       BorrowingHistory borrowingHistory = new BorrowingHistory(book, member, borrowDate, returnDate);
       library.addBorrowingHistory(borrowingHistory);
       System.out.println("Book borrowed successfully.");
   }

   private static void displayBooks(Library library) {
       for (Book book : library.getBooks()) {
           System.out.println("Title: " + book.getTitle());
           System.out.println("Author: " + book.getAuthor());
           System.out.println("Publication Date: " + book.getPublicationDate());
           System.out.println("Status: " + book.getStatus());
           System.out.println();
       }
   }

   private static void displayMembers(Library library) {
       for (Member member : library.getMembers()) {
           System.out.println("Name: " + member.getName());
           System.out.println("Email: " + member.getEmail());
           System.out.println("Subscription Status: " + member.getSubscriptionStatus());
           System.out.println();
       }
   }

   private static void displayLibrarians(Library library) {
       for (Librarian librarian : library.getLibrarians()) {
           System.out.println("Username: " + librarian.getUsername());
           System.out.println("Password: " + librarian.getPassword());
           System.out.println();
       }
   }

   private static void displayBorrowingHistory(Library library) {
       for (BorrowingHistory borrowingHistory : library.getBorrowingHistory()) {
           System.out.println("Book Title: " + borrowingHistory.getBook().getTitle());
           System.out.println("Member Name: " + borrowingHistory.getMember().getName());
           System.out.println("Borrow Date: " + borrowingHistory.getBorrowDate());
           System.out.println("Return Date: " + borrowingHistory.getReturnDate());
           System.out.println();
       }
   }

   private static void deleteBook(Library library, Scanner scanner) {
       System.out.print("Enter book title: ");
       String title = scanner.nextLine();
       Book book = null;
       for (Book b : library.getBooks()) {
           if (b.getTitle().equals(title)) {
               book = b;
               break;
           }
       }
       
       if (book == null) {
           System.out.println("Book not found.");
           return;
       }
       
       library.getBooks().remove(book);
       System.out.println("Book deleted successfully.");
   }

   private static void editBook(Library library, Scanner scanner) {
       System.out.print("Enter book title: ");
       String title = scanner.nextLine();
       Book book = null;
       for (Book b : library.getBooks()) {
           if (b.getTitle().equals(title)) {
               book = b;
               break;
           }
       }
       
       if (book == null) {
           System.out.println("Book not found.");
           return;
       }
       
       System.out.print("Enter new title (press enter to keep current title): ");
       String newTitle = scanner.nextLine();
       if (!newTitle.isEmpty()) {
           book.setTitle(newTitle);
       }
       
       System.out.print("Enter new author (press enter to keep current author): ");
       String newAuthor = scanner.nextLine();
       if (!newAuthor.isEmpty()) {
           book.setAuthor(newAuthor);
       }
       
       System.out.print("Enter new publication date (press enter to keep current publication date): ");
       String newPublicationDate = scanner.nextLine();
       if (!newPublicationDate.isEmpty()) {
           book.setPublicationDate(newPublicationDate);
       }
       
       System.out.print("Enter new status (press enter to keep current status): ");
       String newStatus = scanner.nextLine();
       if (!newStatus.isEmpty()) {
           book.setStatus(newStatus);
       }
       System.out.println("Book edited successfully.");
   }
}
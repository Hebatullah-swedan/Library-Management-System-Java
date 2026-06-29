package LibrarySystem;

import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<BorrowingHistory> borrowingHistory;
    private ArrayList<Librarian> librarians;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
        borrowingHistory = new ArrayList<>();
        librarians = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public void addBorrowingHistory(BorrowingHistory borrowingHistory) {
        this.borrowingHistory.add(borrowingHistory);
    }

    public void addLibrarian(Librarian librarian) {
        librarians.add(librarian);
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public ArrayList<Member> getMembers() {
        return members;
    }

    public ArrayList<BorrowingHistory> getBorrowingHistory() {
        return borrowingHistory;
    }

    public ArrayList<Librarian> getLibrarians() {
        return librarians;
    }

}
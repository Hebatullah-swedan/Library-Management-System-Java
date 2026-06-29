package LibrarySystem;

public class BorrowingHistory {

    private Book book;
    private Member member;
    private String borrowDate;
    private String returnDate;

    public BorrowingHistory(Book book, Member member, String borrowDate, String returnDate) {
        this.book = book;
        this.member = member;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

}
package LibrarySystem;

public class Book {

    private String title;
    private String author;
    private String publicationDate;
    private String status;

    public Book(String title, String author, String publicationDate, String status) {
        this.title = title;
        this.author = author;
        this.publicationDate = publicationDate;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPublicationDate(String publicationDate) {
        this.publicationDate = publicationDate;
    }

}
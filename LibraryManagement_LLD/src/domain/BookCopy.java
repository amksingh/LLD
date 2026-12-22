package domain;

public class BookCopy {

    private String barcode;
    private Book book;
    private BookStatus bookStatus;

    public BookCopy(String barcode, Book book) {
        this.barcode = barcode;
        this.book = book;
        this.bookStatus = BookStatus.AVAILABLE;
    }

    public String getBarcode() {
        return barcode;
    }

    public Book getBook() {
        return book;
    }

    public BookStatus getBookStatus() {
        return bookStatus;
    }

    public void setBookStatus(BookStatus bookStatus) {
        this.bookStatus = bookStatus;
    }
}

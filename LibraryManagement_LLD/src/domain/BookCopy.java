package domain;

import java.util.UUID;

public class BookCopy {
    private UUID barcode;
    private Book book;
    private BookStaus status;

    public BookCopy(Book book) {
        this.book = book;
        this.status = BookStaus.AVAILABLE;
        this.barcode = UUID.randomUUID();
    }

    public  boolean isAvailable(){
        return status == BookStaus.AVAILABLE;
    }

    public UUID getBarcode() {
        return barcode;
    }

    public Book getBook() {
        return book;
    }

    public  void setStatus(BookStaus status){
        this.status = status;
    }

    public boolean isReserved() {
        return status == BookStaus.RESERVED;
    }
}
